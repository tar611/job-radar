# Job Radar

A Spring Boot service that finds fresh entry-level job postings straight from company job boards.

The goal: pull postings from company boards, store them in PostgreSQL, and send a daily email digest of anything posted in the last 48 hours.

## Current status

**Milestone 1 of 6 is complete.** The app pulls Stripe's open roles from the public [Greenhouse Job Board API](https://developers.greenhouse.io/job-board.html) and prints each one when it starts:

```
Account Executive, AI Sales|2026-09-18|San Francisco, CA|https://stripe.com/jobs/search?gh_jid=8138044
```

Each line shows the job title, first-published date, location and posting link.

## How it works

- `StartupRunner` is a `CommandLineRunner`, so Spring runs it once at startup.
- It calls the Greenhouse API with Spring's `RestClient`.
- The JSON response maps onto three Java records that mirror its shape:
  - `GreenHouseJobResponse`: the outer object, holding the list of jobs
  - `GreenHouseJob`: one posting (id, title, location, URL, publish date)
  - `Location`: the nested location object
- Fields the app doesn't need are ignored during JSON mapping.

## Running it

Requirements: Java 17 or newer. Maven doesn't need to be installed, because the project includes the Maven wrapper (`./mvnw`).

```sh
git clone https://github.com/tar611/job-radar.git
cd job-radar
./mvnw spring-boot:run
```

The job list prints to the terminal after the startup logs. The app then keeps running as a web server on port 8080. Press `Ctrl+C` to stop it.

## Roadmap

1. ✅ **Fetch one board**: call a Greenhouse board and print its postings
2. **Store it**: PostgreSQL (in Docker) with Spring Data JPA, without duplicate postings, plus the first JUnit tests
3. **More sources**: more companies, plus the Lever and Ashby job boards, behind one shared `JobSource` interface
4. **Schedule and score**: refresh every few hours, filter for entry-level roles, score by keywords
5. **API and digest**: REST endpoints to filter postings by date and score, and a daily email of new postings
6. **Ship it**: Dockerfile, GitHub Actions CI, AWS deployment

## Tech

Java 17 · Spring Boot 4 · Maven
