# Job Radar: learning plan

A Spring Boot service that pulls fresh entry-level postings from company job boards, stores them in Postgres, and emails a daily digest of anything under 48 hours old.

**Rule:** Tyler writes the code. Claude explains concepts, points to docs, reviews code, gives hints. Claude does not write the project code.
**Commit habit:** small commits, several days a week, with clear messages.

## Milestones

1. **Fetch one board**: Spring Boot app that calls one Greenhouse board and prints the postings. ← START HERE
2. **Store it**: PostgreSQL (in Docker) + Spring Data JPA, no duplicate postings; first JUnit tests.
3. **More sources**: more companies + Lever/Ashby, behind one shared `JobSource` interface.
4. **Schedule + score**: `@Scheduled` job every few hours, entry-level filter, keyword scoring.
5. **API + digest**: REST endpoints (filter by date/score), daily email of fresh postings.
6. **Ship it**: Dockerfile, GitHub Actions CI, AWS deploy, README with diagram + live link.

## Your setup (checked 2026-12-18)

- Java 17: installed ✓ (Spring Boot needs 17+)
- Docker Desktop: installed ✓ (used for Postgres in milestone 2)
- VS Code + Java Extension Pack: installed ✓
- Maven: not needed; the project includes `./mvnw`

## Milestone 1: Fetch one board

### Step 1: Generate the project
Go to https://start.spring.io and choose:
- Project: **Maven** · Language: **Java** · Spring Boot: newest version *without* SNAPSHOT/M/RC
- Group: `com.tar611` · Artifact: `job-radar` · Packaging: Jar · Java: **17**
- Dependencies: **Spring Web** only. (You'll add the others later, one at a time, so you learn what each does.)

Click Generate, unzip, and move the contents into this `~/job-radar` folder (keep this file).

### Step 2: Run it
```sh
cd ~/job-radar
./mvnw spring-boot:run
```
Success = log line `Started JobRadarApplication` and it keeps running on port 8080. Stop with Ctrl+C.
Then: `git init`, commit ("Generate Spring Boot project"), create a public `job-radar` repo on GitHub, push.

### Step 3: Look at the data before writing code
Open in your browser:
https://boards-api.greenhouse.io/v1/boards/stripe/jobs

It's JSON: `{ "jobs": [ ... ] }`. For each job, note `id`, `title`, `location.name`, `absolute_url`, `first_published`.

### Step 4: Your task
When the app starts, fetch that URL and print each job as one line:
```
2026-12-15 | Software Engineer, New Grad | Seattle, WA | https://...
```

Concepts you'll need (look these up, try first, then ask):
- **Java records**: one for a job, one for the `{ "jobs": [...] }` wrapper. Name fields to match the JSON.
- **`RestClient`**: Spring's HTTP client; `.get().uri(...).retrieve().body(YourWrapper.class)`.
- **`CommandLineRunner`**: a bean whose `run()` method executes once at startup.
- **Nested JSON**: `location` is an object, not a string. How do you model that with records?
- Unknown JSON fields: does Spring fail on them, or ignore them?

**Done when:** it prints all postings, and you can explain what every line does. Commit + push.

**Stretch:** print only titles containing "Junior", "New Grad", "Entry", "Associate", or "I " (as in "Engineer I"). Sort newest first.
