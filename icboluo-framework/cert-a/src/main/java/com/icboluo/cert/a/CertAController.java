package com.icboluo.cert.a;

import tools.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/cert-a")
public class CertAController {

    private final HttpClient httpsClient;
    private final X509Certificate certBCertificate;
    private final ObjectMapper objectMapper;
    private final String certBBaseUrl;

    public CertAController(HttpClient httpsClient,
                           X509Certificate certBCertificate,
                           ObjectMapper objectMapper,
                           @Value("${cert-b.base-url}") String certBBaseUrl) {
        this.httpsClient = httpsClient;
        this.certBCertificate = certBCertificate;
        this.objectMapper = objectMapper;
        this.certBBaseUrl = certBBaseUrl;
    }

    /**
     * 通过 HTTPS 调用 cert-b：GET /cert-a/call?name=icboluo
     */
    @GetMapping("/call")
    public Map<String, Object> call(@RequestParam(defaultValue = "icboluo") String name) throws Exception {
        String url = certBBaseUrl + "/cert-b/hello?name=" + URLEncoder.encode(name, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        HttpResponse<String> response = httpsClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IllegalStateException("cert-b HTTPS 调用失败，HTTP " + response.statusCode());
        }
        Map<?, ?> certBBody = objectMapper.readValue(response.body(), Map.class);
        return Map.of(
                "service", "cert-a",
                "callUrl", url,
                "tlsVersion", response.sslSession().map(session -> session.getProtocol()).orElse("N/A"),
                "trustedServerCertSubject", certBCertificate.getSubjectX500Principal().getName(),
                "certBResponse", certBBody
        );
    }
}
