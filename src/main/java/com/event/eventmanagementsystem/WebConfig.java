package com.event.eventmanagementsystem;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.format.datetime.standard.DateTimeFormatterRegistrar;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.format.DateTimeFormatter;

/**
 * Global configuration to ensure Spring MVC uses the standard YYYY-MM-DD format
 * for all LocalDate objects coming from HTML forms. This prevents 400 Bad Request errors.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        DateTimeFormatterRegistrar registrar = new DateTimeFormatterRegistrar();

        // This explicitly sets the global format for LocalDate (YYYY-MM-DD)
        registrar.setDateFormatter(DateTimeFormatter.ISO_DATE);

        registrar.registerFormatters(registry);
    }
}
