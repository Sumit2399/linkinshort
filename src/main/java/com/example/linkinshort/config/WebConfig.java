package com.example.linkinshort.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * This class provides custom configuration for Spring Web MVC.
 * It's used here to forcefully register a JSON message converter,
 * which resolves issues where the default auto-configuration fails.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // This manually adds the Jackson JSON converter to Spring's list of available converters.
        // It ensures that the application always knows how to convert Java objects to JSON.
        converters.add(new MappingJackson2HttpMessageConverter());
    }
}
