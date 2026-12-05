# Laboratory Work 13 — Asynchrony, Scheduling and Caching

Student: Orynbay Aruzhan  
Group: IT1-2408IS  
Register position: 15  
Variant: `(15 mod 12) + 1 = 4`  
Branch: `lab13`

## Environment and variants

- Spring Boot 4.1.1 / Java 25 / PostgreSQL / Maven
- Redis 7 via Rancher Desktop (Moby); `redis-cli ping` returned `PONG`
- Cache: `AuthorService.byId` / Redis / serializable `AuthorDto` / TTL 10 minutes
- Async task: audit log write / pool core 4, max 8, queue 50, prefix `async-`
- Scheduled job: popular-books refresh / `fixedRate = 600000` ms / `sched-` thread
- Load: 300 ms blocking delay / Tomcat platform pool 10 / concurrency 150
- HTTP load generator: ApacheBench (`ab`) with `-k -l -r`

## Task 1 — Redis caching

1. GET `/api/lab13/authors/1` returned Joshua Bloch. The first read was observed with SQL tracing.
2. Repeating the same GET returned the cached author. The SQL log should be assessed with the request timestamps, because an update also causes a SELECT.
3. PUT `/api/lab13/authors/1` changed the name to `Joshua Bloch Updated`; the subsequent GET returned the changed name.
4. GET `/actuator/caches` exposed the `authors` cache.
5. `redis-cli KEYS 'authors*'` returned `authors::1`.
6. `AuthorService.update` and `delete` are annotated with `@CacheEvict`.

## Task 2 — @Async

| Execution mode | HTTP response time |
|---|---:|
| `audit/self?id=1` (self-invocation) | 2.071634 s |
| `audit/async?id=2` (@Async via Spring proxy) | 0.025899 s |

The asynchronous endpoint returned approximately 80 times sooner, but the audit operation itself still ran for about two seconds on a separate thread.

## Task 3 — @Scheduled

`PopularBooksJob.refresh()` runs with `@Scheduled(fixedRate=600000, initialDelay=2000)`. The runtime log displayed `[LAB13] popular books refreshed: [] on thread=sched-1`. The initial run is confirmed. A second log 10 minutes later was not captured.

## Tasks 4 and 5 — Benchmarks

All planned runs: **2000 total requests, concurrency 150**, with **500-request warm-up at concurrency 50**, 300 ms delay. The final MVC comparison used identical `-k -l -r` flags. The WebFlux /blocking run terminated early; missing values must not be guessed.

| Configuration | Concurrency | req/s | p50 ms | p99 ms | Errors |
|---|---:|---:|---:|---:|---|
| MVC, platform threads (Tomcat 10) | 150 | 32.59 | 4576 | 4886 | 0 |
| MVC, virtual threads | 150 | 432.08 | 308 | 324 | 0 |
| WebFlux, Mono.delay | 150 | 426.93 | 311 | 329 | 6 receive failures |
| WebFlux, event-loop Thread.sleep | 150 | N/A (aborted at 745/2000) | N/A | N/A | 10 failures; test aborted |
| WebFlux, boundedElastic | 150 | 234.95 | 606 | 1213 | 0 |

### Calculated ceiling

`10 platform threads / 0.300 seconds = 33.33 requests/second`

Platform throughput 32.59 req/s was approximately 97.8% of the 33.33 req/s ideal ceiling. Virtual-thread throughput was approximately 13.26 times the platform result.

### Five-sentence interpretation

1. With 10 Tomcat platform threads and a 300 ms blocking delay, the theoretical ceiling is 10 / 0.300 = **33.33 requests per second**.
2. The measured platform-thread throughput was **32.59 requests/s**, slightly below the ideal due to request dispatch and system overhead.
3. Virtual threads reached **432.08 requests/s** at concurrency 150 because blocking waits no longer occupy an operating-system thread each.
4. Non-blocking WebFlux achieved **426.93 requests/s** with **six receive failures**, whereas the event-loop blocking run **aborted after 745 requests and ten connection failures**, so no valid complete RPS value is available.
5. Offloading blocking sleep to boundedElastic completed all requests at **234.95 requests/s** with no failures, but worker-pool limits and scheduling overhead prevented it from matching non-blocking Mono.delay.

## Reproduction commands

```bash
./mvnw clean verify
./mvnw spring-boot:run -Dspring-boot.run.profiles=lab13
./mvnw spring-boot:run -Dspring-boot.run.profiles=lab13,perf
./mvnw spring-boot:run -Dspring-boot.run.profiles=lab13,perf,vt
./mvnw -f reactive-demo/pom.xml spring-boot:run
ab -k -l -r -n 2000 -c 150 http://localhost:8080/api/slow
ab -k -l -r -n 2000 -c 150 http://localhost:8081/slow
ab -k -l -r -n 2000 -c 150 http://localhost:8081/blocking
ab -k -l -r -n 2000 -c 150 http://localhost:8081/fixed
```

## Evidence and transparency

- Original screenshots dated 5 December 2026 are embedded uncropped in the accompanying report.
- Terminal output confirms `git push -u origin lab13` succeeded.
- /blocking had no complete throughput measurement; the aborted result is recorded without invention.
- /slow had six receive failures, which are included rather than hidden.
- Public benchmark routes are enabled only under the local lab13 profile; do not deploy those permissions to production.
