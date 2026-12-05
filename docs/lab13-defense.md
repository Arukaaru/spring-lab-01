# Laboratory Work 13 — Written Defence (Variant 4)

**1. Local Redis cache across two instances.** If one instance updates an author and evicts only its own cache, the other instance may still return the old value until its TTL expires (10 minutes). With one shared Redis cache, both instances normally see the same cached entry and an eviction propagates through the shared store. Cross-instance consistency still requires considering races and deployments.

**2. Why pass an identifier to the async task?** A detached JPA entity can be stale and its lazy-loaded relations may be unavailable after the caller's transaction ends. Passing a scalar ID makes the boundary explicit; the async task can use its own transaction to read or write needed data. Our implementation passes an audit record ID.

**3. Executor: 55 tasks, core 4, max 8, queue 50.** Initially, four tasks occupy core workers, the next fifty wait in the queue, and the 55th task causes a fifth worker to start. At that point five tasks run, fifty wait, and none are rejected. This assumes the tasks arrive together and none has finished.

**4. Predicted platform-thread ceiling.** With ten Tomcat request threads and 300 ms waiting per request, the ideal ceiling is 10/0.3 = 33.33 requests/s. Actual throughput can differ due to request handling, network overhead, queueing, connection and load-generator effects. Substitute the measured value and describe it.

**5. Virtual threads: new bottlenecks.** Sleeping no longer holds one platform thread per request, so throughput can rise, but CPU, memory, connection acceptance, external services and database pools still limit throughput. If the endpoint queried PostgreSQL, the datasource connection pool and query latency would likely dominate.

**6. Why WebFlux blocking collapses.** Reactor Netty has only a small number E of event-loop threads. If each blocks for 0.3 seconds, a rough ceiling is E/0.3 requests/s under idealized conditions. Determine E from logs or system information and compare with actual numbers instead of inventing them.

**7. Why boundedElastic may recover only part.** It removes the sleep from the event loop, but boundedElastic itself has a finite pool/queue and scheduling/context-switching overhead. Under heavy load these become new limits.

**8. Should the catalogue be rewritten entirely using WebFlux?** Not necessarily. Redis caching and asynchronous audit operations can improve the existing MVC service without a rewrite. The legacy code uses blocking Spring Data JPA and a small synchronous catalogue, so using WebFlux would still require shifting JDBC/JPA off event-loop threads. It would also increase complexity and migration/testing cost.

For the written defence, insert your own measured RPS, p50, p99 and errors from `docs/lab13-results/*.txt` and explain any mismatch against the theoretical ceiling.
