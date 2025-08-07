package com.example.linkinshort.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ShortenUrlResponse {
    private String shortUrl;
    private String longUrl;

    // Manually added constructor to resolve potential IDE compilation issues with Lombok.
    // This replaces the @AllArgsConstructor annotation.
    public ShortenUrlResponse(String shortUrl, String longUrl) {
        this.shortUrl = shortUrl;
        this.longUrl = longUrl;
    }
}