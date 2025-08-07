package com.example.linkinshort.repository;

import com.example.linkinshort.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    Optional<UrlMapping> findByShortCode(String shortCode);

    // New method to find an existing entry by the original long URL
    Optional<UrlMapping> findByLongUrl(String longUrl);
}
