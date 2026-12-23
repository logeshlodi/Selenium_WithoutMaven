package support;

import java.io.File;

/**
 * Builds file:// URLs for the local pages in practice-pages/.
 *
 * Many public demo sites that these examples first used have changed or gone
 * offline, and search engines block automated browsers. The local pages keep
 * the same elements, so the lessons still work, offline and in CI.
 *
 * Run the examples from the Selenium_WithoutMaven folder (the scripts and the
 * Eclipse project both do), because the path below is relative to it.
 */
public final class PracticePages {

	private static final File FOLDER = new File("practice-pages");

	private PracticePages() {
	}

	/** For example {@code PracticePages.url("alerts.html")}. */
	public static String url(String page) {
		File file = new File(FOLDER, page);
		if (!file.isFile()) {
			throw new IllegalStateException("Practice page not found: " + file.getAbsolutePath()
					+ ". Run the example from the Selenium_WithoutMaven folder.");
		}
		return file.toURI().toString();
	}
}
