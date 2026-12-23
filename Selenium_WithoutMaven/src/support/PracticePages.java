package support;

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
 * Serves the local pages in practice-pages/ (and the files in testdata/) on http://localhost.
 *
 * Why: many public demo sites that these examples first used have changed or gone offline, and
 * search engines block automated browsers. The local pages keep the same elements, so the lessons
 * still work, offline and in CI.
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
			"png", "image/png");

	private static HttpServer server;

	private PracticePages() {
	}

	/** For example {@code PracticePages.url("alerts.html")} returns http://localhost:PORT/practice-pages/alerts.html. */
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
			Path file = ROOT.resolve(exchange.getRequestURI().getPath().substring(1)).normalize();
			// Serve only practice-pages/ and testdata/, never other files on the computer.
			boolean allowed = file.startsWith(ROOT.resolve("practice-pages")) || file.startsWith(ROOT.resolve("testdata"));
			if (!allowed || !Files.isRegularFile(file)) {
				exchange.sendResponseHeaders(404, -1);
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
