package io.github.logeshlodi.selenium.support;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

/**
 * Chooses the page an example opens: the live practice site (the default), or its local copy in
 * practice-pages/ served on http://localhost (with -Dpages=local).
 *
 * Every browser example opens a public practice site by default, because that is what you will
 * automate at work: real pages, with their delays, adverts and changes. Each local copy in
 * practice-pages/ keeps the ids, names and structure of the live page it stands for, so the same
 * locators work on both. The fast pull-request check (build.yml) runs the examples on the local
 * copies, so a site that is down for an hour does not block a change; the live run
 * (live-sites.yml) runs them on the real sites.
 *
 *   ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample                            live site
 *   JAVA_OPTS=-Dpages=local ./scripts/run.sh io.github.logeshlodi.selenium.classic.webelements.AlertExample    local copy
 *
 * (December 2026: before this, 44 examples opened only the local copies. They now open the live
 * sites by default; see docs/live-sites.md for which site each one uses.)
 *
 * Why a web server instead of file:// links: browsers treat file:// pages differently from real
 * sites (for example for alerts, downloads and cookies). The JDK's built-in HttpServer makes the
 * pages behave like a real site with a few lines of code and no extra library.
 *
 * Run the examples from the Selenium_WithoutMaven folder (the scripts and the Eclipse project
 * both do), because the paths below are relative to it.
 */
public final class PracticePages {

	private static final Path ROOT = new File(".").getAbsoluteFile().toPath().normalize();
	private static final Map<String, String> TYPES = Map.of(
			"html", "text/html; charset=utf-8",
			"txt", "text/plain; charset=utf-8",
			"csv", "text/csv; charset=utf-8",
			"png", "image/png",
			"jpg", "image/jpeg",
			"svg", "image/svg+xml",
			"css", "text/css; charset=utf-8",
			"js", "text/javascript; charset=utf-8");

	private static HttpServer server;

	private PracticePages() {
	}

	/** True with -Dpages=local (or the environment variable PRACTICE_PAGES=local): open the local copies. */
	public static boolean local() {
		String mode = System.getProperty("pages", System.getenv("PRACTICE_PAGES"));
		return "local".equalsIgnoreCase(mode == null ? "" : mode.strip());
	}

	/**
	 * The page an example opens: {@code liveUrl} by default, or the local copy {@code localPage}
	 * (a path under practice-pages/) with -Dpages=local. For example
	 * {@code PracticePages.page("theinternet/javascript_alerts.html", "https://the-internet.herokuapp.com/javascript_alerts")}.
	 */
	public static String page(String localPage, String liveUrl) {
		return local() ? url(localPage) : liveUrl;
	}

	/** For example {@code PracticePages.url("theinternet/login.html")} returns http://localhost:PORT/practice-pages/theinternet/login.html, whatever the mode. */
	public static synchronized String url(String page) {
		if (!Files.isRegularFile(ROOT.resolve("practice-pages").resolve(page))) {
			throw new IllegalStateException("Practice page not found: practice-pages/" + page
					+ ". Run the example from the Selenium_WithoutMaven folder.");
		}
		if (server == null) {
			start();
		}
		return "http://localhost:" + server.getAddress().getPort() + "/practice-pages/" + page;
	}

	private static void start() {
		try {
			// Port 0 = any free port. Only this computer (loopback) can connect.
			server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
		} catch (IOException e) {
			throw new IllegalStateException("Could not start the practice page server", e);
		}
		server.createContext("/", PracticePages::handle);
		// The server's own thread copies the "daemon" setting of the thread that starts it.
		// Starting it from a daemon thread means it never keeps the program running after main() ends.
		Thread starter = new Thread(server::start, "practice-page-server");
		starter.setDaemon(true);
		starter.start();
		try {
			starter.join();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private static void handle(HttpExchange exchange) throws IOException {
		try (exchange) {
			String path = exchange.getRequestURI().getPath();
			// practice-pages/theinternet/status_codes/<code> answers with that status code, like the-internet's
			// page of the same name (for BrokenLinksImagesExample); 301 redirects back to the list.
			java.util.regex.Matcher status = java.util.regex.Pattern.compile("/practice-pages/theinternet/status_codes/(\\d{3})").matcher(path);
			if (status.matches()) {
				int code = Integer.parseInt(status.group(1));
				if (code >= 300 && code < 400) {
					exchange.getResponseHeaders().set("Location", "/practice-pages/theinternet/status_codes.html");
				}
				byte[] page = ("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\"><title>Status Codes</title></head>"
						+ "<body><p>This page returned a " + code + " status code.</p></body></html>").getBytes(java.nio.charset.StandardCharsets.UTF_8);
				exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
				exchange.sendResponseHeaders(code, page.length);
				try (OutputStream out = exchange.getResponseBody()) {
					out.write(page);
				}
				return;
			}
			Path file = ROOT.resolve(path.substring(1)).normalize();
			// Serve only practice-pages/ and testdata/, never other files on the computer.
			boolean allowed = file.startsWith(ROOT.resolve("practice-pages")) || file.startsWith(ROOT.resolve("testdata"));
			if (!allowed || !Files.isRegularFile(file)) {
				// A page like the one most web servers send, so a "broken link" check can read its title.
				byte[] notFound = ("<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\"><title>404 Not Found</title>"
						+ "</head><body><h1>Not Found</h1><p>The requested page was not found on this server.</p></body></html>")
						.getBytes(java.nio.charset.StandardCharsets.UTF_8);
				exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
				exchange.sendResponseHeaders(404, notFound.length);
				try (OutputStream out = exchange.getResponseBody()) {
					out.write(notFound);
				}
				return;
			}
			String name = file.getFileName().toString();
			String extension = name.substring(name.lastIndexOf('.') + 1);
			exchange.getResponseHeaders().set("Content-Type", TYPES.getOrDefault(extension, "application/octet-stream"));
			byte[] body = Files.readAllBytes(file);
			exchange.sendResponseHeaders(200, body.length);
			try (OutputStream out = exchange.getResponseBody()) {
				out.write(body);
			}
		}
	}
}
