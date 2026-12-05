package kz.iitu.reactivedemo;

import java.time.Duration;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
public class SlowReactiveController {
    @GetMapping("/slow")
    public Mono<Map<String, Object>> nonBlocking() {
        return Mono.delay(Duration.ofMillis(300))
                .map(t -> Map.<String, Object>of("ok", true,
                        "thread", Thread.currentThread().getName()));
    }

    // Intentionally bad: Thread.sleep blocks the Reactor Netty event loop.
    @GetMapping("/blocking")
    public Mono<Map<String, Object>> blocking() throws InterruptedException {
        Thread.sleep(300);
        return Mono.just(Map.<String, Object>of("ok", true,
                "thread", Thread.currentThread().getName()));
    }

    @GetMapping("/fixed")
    public Mono<Map<String, Object>> fixed() {
        return Mono.fromCallable(() -> {
                    Thread.sleep(300);
                    return Map.<String, Object>of("ok", true,
                            "thread", Thread.currentThread().getName());
                })
                .subscribeOn(Schedulers.boundedElastic());
    }
}
