package kz.iitu.springlab01.lab13;

import kz.iitu.springlab01.reviews.Review;
import kz.iitu.springlab01.reviews.ReviewRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PopularBooksJob {
    private static final Logger log = LoggerFactory.getLogger(PopularBooksJob.class);
    private final ReviewRepository repository;
    private volatile List<Long> popularIds = List.of();

    public PopularBooksJob(ReviewRepository repository) { this.repository = repository; }

    // Variant 4: fixedRate 10 minutes; initial delay makes the first run demonstrable.
    @Scheduled(fixedRate = 600_000, initialDelay = 2_000)
    public void refresh() {
        Map<Long, Long> counts = repository.findAll().stream()
                .collect(Collectors.groupingBy(Review::getBookId, Collectors.counting()));
        popularIds = counts.entrySet().stream()
                .sorted(Comparator.<Map.Entry<Long, Long>>comparingLong(Map.Entry::getValue)
                        .reversed().thenComparingLong(Map.Entry::getKey))
                .limit(5).map(Map.Entry::getKey).toList();
        log.info("[LAB13] popular books refreshed: {} on thread={}",
                popularIds, Thread.currentThread().getName());
    }
    public List<Long> currentPopularIds() { return popularIds; }
}
