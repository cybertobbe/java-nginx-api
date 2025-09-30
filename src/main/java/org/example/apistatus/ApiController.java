package org.example.apistatus;



import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api")
public class ApiController {

    private Random random = new Random();

    @GetMapping("/status")
    public Map<String, String> getStatus() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "OK");
        status.put("timestamp", Instant.now().toString());
        status.put("version", "1.0");
        status.put("message", "Java API running in Docker");
        return status;
    }

    @GetMapping("/random")
    public Map<String, Object> getRandom() {
        Map<String, Object> result = new HashMap<>();
        result.put("randomNumber", random.nextInt(1000));
        result.put("timestamp", Instant.now().toString());
        return result;
    }

    @GetMapping("/greet/{name}")
    public Map<String, String> greet(@PathVariable String name) {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello " + name + "!");
        response.put("timestamp", Instant.now().toString());
        return response;
    }
}
