package com.example.linkinshort.controller;

import com.example.linkinshort.dto.ShortenUrlRequest;
import com.example.linkinshort.dto.ShortenUrlResponse;
import com.example.linkinshort.service.UrlShortenerService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@RestController
public class UrlShortenerController {

    @Autowired
    private UrlShortenerService urlShortenerService;

    /**
     * Creates a short URL.
     * By returning the DTO object directly and using the @ResponseStatus annotation,
     * we let Spring Boot handle the JSON conversion and response creation.
     * This is a cleaner approach and can resolve underlying HttpMessageConverter issues.
     */
    @PostMapping("/api/shorten")
    @ResponseStatus(HttpStatus.CREATED) // This annotation sets the HTTP status code to 201
    public ShortenUrlResponse shortenUrl(@Valid @RequestBody ShortenUrlRequest request) {
        return urlShortenerService.shortenUrl(request);
    }

    @GetMapping("/{shortCode}")
    public void redirectToLongUrl(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        String longUrl = urlShortenerService.getLongUrl(shortCode);
        response.sendRedirect(longUrl);
    }
}
