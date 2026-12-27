# Security policy

This is a learning repository: it contains example code and local practice pages, not a deployed application.

## Reporting a problem

If you find a security problem, such as a committed secret, an unsafe example, or a jar in `libraries.txt`
with a known vulnerability, please open a GitHub issue **without** the secret itself, or use
GitHub's private vulnerability reporting for this repository if it is turned on.

## What the repository does to stay safe

- Every jar is downloaded from Maven Central and checked against the SHA-256 in `libraries.txt`.
- A weekly workflow lists newer Selenium and AShot releases; Dependabot keeps the GitHub Actions current.
- The practice page server listens on the loopback address only and serves only `practice-pages/` and `testdata/`.
- The only logins in the code are the public demo logins that the practice sites print on their own pages
  (the-internet's tomsmith, Sauce Demo's standard_user, admin/admin for basic authentication).

## Notes for learners

- `acceptInsecureCerts(true)` (see `handleUntrustedSSL_*`) is for test environments only.
- Only load browser extensions you trust; the `.crx` files in `extensions/` are third-party and kept for the
  extension lessons only.
- Never put real passwords or tokens in test code; read them from environment variables or a secret store.
