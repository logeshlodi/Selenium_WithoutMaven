package io.github.logeshlodi.selenium.support;

import java.util.Objects;

/**
 * Two tiny checks, so an example that did not do what it teaches fails instead of only printing.
 *
 * A failed check throws {@link AssertionError} ("Check failed: ..."), the example exits with a
 * non-zero code, and scripts/run-examples.sh marks it FAIL. This is what a test framework
 * (JUnit, TestNG) gives you with assertTrue and assertEquals; here it is plain Java on purpose.
 */
public final class Check {

	private Check() {
	}

	/** Prints "Check passed: what", or throws AssertionError "Check failed: what". */
	public static void check(boolean passed, String what) {
		if (!passed) {
			throw new AssertionError("Check failed: " + what);
		}
		System.out.println("Check passed: " + what);
	}

	/** {@link #check} that two values are equal, with both values in the message. */
	public static void checkEquals(Object expected, Object actual, String what) {
		check(Objects.equals(expected, actual), what + " (expected <" + expected + ">, got <" + actual + ">)");
	}
}
