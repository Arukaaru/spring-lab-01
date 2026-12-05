package kz.iitu.springlab01.lab13;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SlowController {
    @GetMapping("/api/slow")
    public Map<String, Object> slow() throws InterruptedException {
        Thread.sleep(300);
        return Map.of("ok", true, "thread", Thread.currentThread().toString());
    }
}
