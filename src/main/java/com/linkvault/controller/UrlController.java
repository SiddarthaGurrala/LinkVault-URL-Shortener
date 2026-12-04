
package com.linkvault.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import com.linkvault.dto.CreateUrlRequest;
import com.linkvault.entity.UrlEntity;
import com.linkvault.service.UrlService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/urls")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    // Create a short URL
    @PostMapping
    public UrlEntity createShortUrl(
            @Valid @RequestBody CreateUrlRequest request) {

        return urlService.createShortUrl(request);
    }

    // Redirect short URL to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectUrl(
            @PathVariable String shortCode) {

        UrlEntity entity = urlService.getOriginalUrl(shortCode);

        return ResponseEntity.status(302)
                .header("Location", entity.getOriginalUrl())
                .build();
    }
}
