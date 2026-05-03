package com.devlpsouza.encurtadorurlapi.controller;



import com.devlpsouza.encurtadorurlapi.model.Url;
import com.devlpsouza.encurtadorurlapi.services.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/url")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, String> request) {
        String originalUrl = request.get("url");

        Url url = urlService.shortenUrl(originalUrl);
        Map<String, String> response = new HashMap<>();
        response.put("shortUrl", url.getShortUrl());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Object> redirectToOriginalUrl(@PathVariable String shortUrl) {
        Optional<Url> urlOptional = urlService.findOriginalUrl(shortUrl);
        if (urlOptional.isPresent()) {
            Url url = urlOptional.get();
            return ResponseEntity.status(302).location(URI.create(url.getUrl())).build();
        }

        return ResponseEntity.notFound().build();
    }
}
