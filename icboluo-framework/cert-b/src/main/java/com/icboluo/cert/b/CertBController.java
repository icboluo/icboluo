package com.icboluo.cert.b;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/cert-b")
public class CertBController {

    @GetMapping("/hello")
    public Map<String, Object> hello(@RequestParam(defaultValue = "world") String name,
                                     HttpServletRequest request) {
        return Map.of(
                "service", "cert-b",
                "message", "Hello, " + name + " (from HTTPS)",
                "scheme", request.getScheme(),
                "secure", request.isSecure(),
                "serverPort", request.getServerPort(),
                "timestamp", Instant.now().toString()
        );
    }
}
