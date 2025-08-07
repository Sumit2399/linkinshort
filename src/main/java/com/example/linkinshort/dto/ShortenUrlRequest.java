
package com.example.linkinshort.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import lombok.Data;

@Data
public class ShortenUrlRequest {
    @NotBlank(message = "URL cannot be blank")
    @URL(message = "A valid URL is required")
    private String longUrl;
 // Manually added getter to resolve IDE compilation issues with Lombok.
    // The @Data annotation should normally generate this automatically.
    public String getLongUrl() {
        return this.longUrl;
    }
}