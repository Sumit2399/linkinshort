
package com.example.linkinshort.service;

import com.example.linkinshort.dto.ShortenUrlRequest;
import com.example.linkinshort.dto.ShortenUrlResponse;
import com.example.linkinshort.exception.ResourceNotFoundException;
import com.example.linkinshort.model.UrlMapping;
import com.example.linkinshort.repository.UrlMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class UrlShortenerService {

    @Autowired
    private UrlMappingRepository urlMappingRepository;

    private static final String BASE_URL = "http://localhost:8080/";
    private static final int SHORT_CODE_LENGTH = 7;

    public ShortenUrlResponse shortenUrl(ShortenUrlRequest request) {
        String shortCode = generateUniqueShortCode();
        UrlMapping urlMapping = new UrlMapping(shortCode, request.getLongUrl());
        urlMappingRepository.save(urlMapping);

        String shortUrl = BASE_URL + shortCode;
        return new ShortenUrlResponse(shortUrl, request.getLongUrl());
    }

    public String getLongUrl(String shortCode) {
        UrlMapping urlMapping = urlMappingRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("URL not found for code: " + shortCode));
        return urlMapping.getLongUrl();
    }

    private String generateUniqueShortCode() {
        SecureRandom random = new SecureRandom();
        String shortCode;
        do {
            byte[] bytes = new byte[SHORT_CODE_LENGTH];
            random.nextBytes(bytes);
            shortCode = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
                              .substring(0, SHORT_CODE_LENGTH);
        } while (urlMappingRepository.findByShortCode(shortCode).isPresent());
        return shortCode;
    }
}
