# Laboratory Work 13 — Asynchrony, Scheduling and Caching

Student: Orynbay Aruzhan  
Group: IT1-2408IS  
Register position: 15  
Variant: `(15 mod 12) + 1 = 4`  
Branch: `lab13`

## Variant 4 settings
- Cache: `AuthorService.byId` / Redis / DTO `AuthorDto` / 10-minute TTL
- Async: audit log write / `async-` thread pool (core 4, max 8, queue 50)
- Scheduler: popular-books refresh every 10 minutes / `sched-` thread
- Load: delay 300 ms / platform pool 10 / concurrency 150
- Predicted platform thread ceiling: 10 / 0.300 = **33.33 requests per second**

## Task 1: Redis cache evidence
- First GET `/api/lab13/authors/1` logs SQL: [record your result]
- Second identical GET does not log SQL: [record your result]
- PUT update invalidates the entry; next GET logs SQL: [record your result]
- `GET /actuator/caches` shows `authors`: [record your result]
- `docker exec lab13-redis redis-cli KEYS 'authors*'`: [record your result]

## Task 2: Async / self invocation
- Async endpoint curl `time_total`: [real seconds]
- Self-invocation endpoint curl `time_total`: [real seconds]
- Async log thread and caller thread: [record names]

## Task 3: @Scheduled
- Scheduler log at first run: [paste timestamp, thread name and count]
- Fixed rate: 600000 ms (10 minutes)

## Task 4 & 5: load tests
All runs: **2000 requests**, **150 concurrent**. Warm-up: **500 requests**, **50 concurrent**.

| Configuration | Concurrency | req/s | p50 ms | p99 ms | Errors |
|---|---:|---:|---:|---:|---:|
| MVC, platform (Tomcat 10) | 150 | TBD | TBD | TBD | TBD |
| MVC, virtual | 150 | TBD | TBD | TBD | TBD |
| WebFlux, Mono.delay | 150 | TBD | TBD | TBD | TBD |
| WebFlux, event-loop Thread.sleep | 150 | TBD | TBD | TBD | TBD |
| WebFlux, boundedElastic fix | 150 | TBD | TBD | TBD | TBD |

## Five-sentence explanation (replace with your real observations)
1. With ten platform threads and 300 ms of waiting, Little's law gives a theoretical throughput ceiling of approximately 33.33 requests per second.
2. My measured MVC platform-thread throughput was [X] req/s, which was [below/above] this ideal because [measured reason].
3. Virtual threads changed throughput to [X] req/s under the same 150 concurrent connections because waiting threads require fewer operating-system threads.
4. Non-blocking WebFlux achieved [X] req/s, while blocking on the event loop reduced it to [X] req/s because a small number of event-loop threads were occupied by sleep.
5. Offloading blocking work to boundedElastic produced [X] req/s, but remained limited by its thread pool, scheduling and other system overhead.

## Reproduction
- Run main application: `./mvnw spring-boot:run -Dspring-boot.run.profiles=lab13,perf`
- Run virtual-thread application: `./mvnw spring-boot:run -Dspring-boot.run.profiles=lab13,perf,vt`
- Run WebFlux: `./mvnw -f reactive-demo/pom.xml spring-boot:run`
- Raw benchmark output: `docs/lab13-results/*.txt`
- No results are claimed until the commands have actually been executed.
