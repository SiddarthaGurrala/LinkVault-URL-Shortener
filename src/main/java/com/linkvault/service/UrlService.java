
package com.linkvault.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.linkvault.dto.CreateUrlRequest;
import com.linkvault.entity.UrlEntity;
import com.linkvault.repository.UrlRepository;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    // Create a new short URL
    public UrlEntity createShortUrl(CreateUrlRequest request) {

        String shortCode;

        do {
            shortCode = UUID.randomUUID()
                    .toString()
                    .substring(0, 8);
        } while (urlRepository.existsByShortCode(shortCode));

        UrlEntity entity = new UrlEntity();

        entity.setOriginalUrl(request.getOriginalUrl());
        entity.setShortCode(shortCode);
        entity.setExpireAt(request.getExpireAt());

        return urlRepository.save(entity);
    }

    // Find original URL and handle redirect logic
    public UrlEntity getOriginalUrl(String shortCode) {

        UrlEntity entity = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Short URL not found"));

        if (!entity.isActive()) {
            throw new ResponseStatusException(
                    HttpStatus.GONE,
                    "Short URL is inactive");
        }

        if (entity.getExpireAt() != null &&
                entity.getExpireAt().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(
                    HttpStatus.GONE,
                    "Short URL has expired");
        }

        entity.setClickCount(entity.getClickCount() + 1);

        urlRepository.save(entity);

        return entity;
    }
}
