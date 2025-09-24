package com.sourcr.sourcr.random;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

/**
 * Reuses working endpoints: randomly proxies to /fun/cat or /fun/dog.
 * Avoids new external hosts (and the DNS issues we hit).
 */
@RestController
public class RandomController {

    private final RestTemplate http = new RestTemplate();

    @GetMapping("/fun/random")
    public ResponseEntity<?> random(HttpServletRequest req) {
        String targetPath = (Math.random() < 0.5) ? "/fun/cat" : "/fun/dog";
        URI uri = URI.create(req.getScheme() + "://" + req.getServerName() + ":" + req.getServerPort() + targetPath);
        Object body = http.getForObject(uri, Object.class);
        return ResponseEntity.ok(body);
    }
}
