package com.example.reversestringapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * RESTful controller for reversing strings.
 *
 * Two equivalent ways to call it are exposed:
 *
 *   GET /api/reverse?value=hello        -> query-param style
 *   GET /api/reverse/hello              -> path-variable style
 *
 * @RestController = @Controller + @ResponseBody, so every method's return
 * value is written straight to the HTTP response body (serialized to JSON
 * by Jackson, which Spring Boot wires up automatically) instead of being
 * resolved to a view name.
 */
@RestController
@RequestMapping("/api/reverse")
public class ReverseStringController {

    private final StringReverseService reverseService;

    // Constructor injection - Spring supplies the service bean automatically.
    public ReverseStringController(StringReverseService reverseService) {
        this.reverseService = reverseService;
    }

    /**
     * Query-param version: GET /api/reverse?value=hello
     */
    @GetMapping
    public Map<String, String> reverseQueryParam(@RequestParam("value") String value) {
        return buildResponse(value);
    }

    /**
     * Path-variable version: GET /api/reverse/hello
     */
    @GetMapping("/{value}")
    public Map<String, String> reversePathVariable(@PathVariable("value") String value) {
        return buildResponse(value);
    }

    private Map<String, String> buildResponse(String original) {
        String reversed = reverseService.reverse(original);
        return Map.of(
                "original", original,
                "reversed", reversed
        );
    }
}
