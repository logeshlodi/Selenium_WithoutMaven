package io.github.logeshlodi.selenium.classic.advanced;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Base64;

import org.openqa.selenium.io.Zip;

/**
 * Zips a folder and unzips it again with Selenium's own {@link Zip} helper.
 *
 * Selenium uses this helper internally to send files to a remote browser
 * (for example a Selenium Grid node), which is why it is worth knowing.
 * For everyday zipping in your own code, java.util.zip is the usual choice.
 *
 * Earlier versions unzipped a copyrighted book that was committed to the repo.
 * The example now works on a small sample folder that belongs to this project,
 * and writes its results to output/ (ignored by git).
 */
public class ZipFileExample {

	public static void main(String[] args) throws IOException {
		File sourceFolder = new File("testdata/zip-sample");
		File outputFolder = new File("output/zip");
		outputFolder.mkdirs();
		File zipFile = new File(outputFolder, "zip-sample.zip");
		File unzipFolder = new File(outputFolder, "unzipped");

		// 1. Zip the folder. Zip.zip returns the archive as a Base64 string.
		String base64Zip = Zip.zip(sourceFolder);
		byte[] zipBytes = Base64.getDecoder().decode(base64Zip);
		try (OutputStream stream = new BufferedOutputStream(new FileOutputStream(zipFile))) {
			stream.write(zipBytes);
		}
		System.out.println("Created " + zipFile + " (" + zipBytes.length + " bytes)");

		// 2. Unzip it again into a new folder.
		try (InputStream input = new FileInputStream(zipFile)) {
			Zip.unzip(input, unzipFolder);
		}

		String[] files = unzipFolder.list();
		System.out.println("Unzipped " + (files == null ? 0 : files.length) + " files into " + unzipFolder);
	}

}
