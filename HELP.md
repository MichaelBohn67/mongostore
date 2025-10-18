# Getting Started

### Reference Documentation

For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.6/gradle-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.6/gradle-plugin/packaging-oci-image.html)
* [Spring Configuration Processor](https://docs.spring.io/spring-boot/3.5.6/specification/configuration-metadata/annotation-processor.html)
* [Spring Data MongoDB](https://docs.spring.io/spring-boot/3.5.6/reference/data/nosql.html#data.nosql.mongodb)
* [Spring Boot DevTools](https://docs.spring.io/spring-boot/3.5.6/reference/using/devtools.html)
* [Docker Compose Support](https://docs.spring.io/spring-boot/3.5.6/reference/features/dev-services.html#features.dev-services.docker-compose)

### Guides

The following guides illustrate how to use some features concretely:

* [Accessing Data with MongoDB](https://spring.io/guides/gs/accessing-data-mongodb/)

### Additional Links

These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)

### Docker Compose support

This project contains a Docker Compose file named `compose.yaml` that starts a local MongoDB instance suitable for Linux development machines.

Service defined:

* mongodb: [`mongo:latest`](https://hub.docker.com/_/mongo)
  - Publishes 27017 on the host (localhost:27017)
  - Persists data in a Docker volume `mongo_data`
  - Creates an initial DB `mydatabase` with root user `root`/`secret`

How to run with Docker Compose (recommended on Linux):

1. Make sure Docker Engine and Docker Compose Plugin are installed.
2. From the project root, run: `docker compose up -d`
3. Wait for the healthcheck to pass: `docker compose ps`
4. Connect with mongosh: `mongosh 'mongodb://root:secret@localhost:27017/?authSource=admin'`
5. Stop: `docker compose down` (add `-v` to also remove the volume if you want to delete data)

Spring Boot integration:

- With `spring-boot-docker-compose` on the classpath, Spring Boot can auto-detect the service when you run the app. Alternatively, set:
  `spring.data.mongodb.uri=mongodb://root:secret@localhost:27017/mydatabase?authSource=admin`

### Native Linux installation (alternative to Docker)

If you prefer to install MongoDB directly on your Linux system, use the official repositories. Below are quick steps for common distributions. Always verify on the official docs: https://www.mongodb.com/docs/manual/installation/

Ubuntu/Debian (apt):

1. Import the MongoDB public key and add the repo (example for Ubuntu 22.04, amd64):
   - `curl -fsSL https://pgp.mongodb.com/server-7.0.asc | sudo gpg --dearmor -o /usr/share/keyrings/mongodb-server-7.0.gpg`
   - `echo "deb [ arch=amd64,arm64 signed-by=/usr/share/keyrings/mongodb-server-7.0.gpg ] https://repo.mongodb.org/apt/ubuntu jammy/mongodb-org/7.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-7.0.list`
2. Install and enable:
   - `sudo apt update && sudo apt install -y mongodb-org`
   - `sudo systemctl enable --now mongod`
3. Check status and logs:
   - `systemctl status mongod`
   - `journalctl -u mongod --no-pager -n 100`

RHEL/CentOS/Rocky/Alma (dnf/yum):

1. Create repo file `/etc/yum.repos.d/mongodb-org-7.0.repo` with:
   ```
   [mongodb-org-7.0]
   name=MongoDB Repository
   baseurl=https://repo.mongodb.org/yum/redhat/$releasever/mongodb-org/7.0/$basearch/
   gpgcheck=1
   enabled=1
   gpgkey=https://pgp.mongodb.com/server-7.0.asc
   ```
2. Install and enable:
   - `sudo dnf install -y mongodb-org` (or `sudo yum install -y mongodb-org`)
   - `sudo systemctl enable --now mongod`

Basic commands:
- `mongosh` to open a shell.
- Default config: `/etc/mongod.conf`; data dir: `/var/lib/mongo`; logs: `/var/log/mongodb/mongod.log`.

Security note:
- For local development you can use the defaults. For remote access, configure authentication, bindIp, and firewall rules.

Please review the image tags and versions to match your environment and production needs.

---

## Testing & Mutation Testing

- Run unit tests:
  - ./gradlew test
- Run formatting check:
  - ./gradlew spotlessCheck (apply fixes with ./gradlew spotlessApply)
- Run mutation testing with PIT (JUnit 5):
  - ./gradlew pitest
  - Reports: build/reports/pitest/index.html

Recommended workflow (TDD):
1. Write a failing unit test for the next small behavior.
2. Implement the minimal production code to make the test pass.
3. Refactor while keeping tests green.
4. Run PIT to ensure tests are strong against mutations.


## CI/CD and GitHub configuration

- Continuous Integration is provided via GitHub Actions (see .github/workflows/ci.yml):
  - Validates Gradle wrapper
  - Sets up Java 21 (Temurin)
  - Runs `./gradlew clean build -x pitest` (Spotless check and tests included). PIT is skipped in CI for speed; run locally when needed.
- Security analysis via CodeQL (see .github/workflows/codeql.yml):
  - Runs on PRs and weekly schedule.
- Dependency updates via Dependabot (see .github/dependabot.yml):
  - Weekly checks for Gradle dependencies and GitHub Actions.

Reproducing CI locally:
- `./gradlew clean build -x pitest`

Troubleshooting CI failures:
- Check test reports uploaded as artifacts on the CI run.
- Run locally with `--stacktrace` for detailed errors: `./gradlew test --stacktrace`.
- Ensure formatting with `./gradlew spotlessApply`.
