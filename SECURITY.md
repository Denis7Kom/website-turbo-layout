# Security Policy

## Supported versions

The current active version of VibeShop is the only supported version.

| Version | Supported |
| ------- | --------- |
| main    | Yes       |
| older branches | No |

## Reporting a vulnerability

If you find a security issue, do not open a public GitHub issue.

Instead, contact the maintainers privately.

Please include:

- affected page or feature;
- steps to reproduce;
- expected impact;
- screenshots or logs if available;
- suggested fix, if known.

## Security scope

Security-sensitive areas include:

- authentication;
- registration;
- user profile;
- shopping cart;
- order flow;
- payment integration;
- admin functionality;
- API endpoints;
- database-related logic.

## Do not report

Do not report issues based only on:

- theoretical vulnerabilities without reproduction steps;
- automated scanner output without validation;
- attacks requiring full access to a developer machine;
- issues already fixed in the latest branch.

## Sensitive data

Never commit or publish:

- passwords;
- API keys;
- payment provider credentials;
- database dumps;
- private user data.

## How this repository is checked

| Check | What it does |
|---|---|
| CodeQL (default setup) | Static analysis of the Java and JavaScript code on every PR and weekly |
| Dependency review | Blocks a PR that adds a dependency with a high or critical advisory |
| Dependabot | Security updates, plus weekly updates for GitHub Actions |
| Secret scanning + push protection | Blocks commits that contain known credential formats |

Database credentials come from the `VIBESHOP_DB_USER` and `VIBESHOP_DB_PASSWORD`
environment variables and are never stored in the repository.

The jars in `VibeShop/src/main/webapp/WEB-INF/lib` (MySQL Connector/J, jBCrypt) are not
tracked by Dependabot. Check them against the GitHub Advisory Database when you update them.
