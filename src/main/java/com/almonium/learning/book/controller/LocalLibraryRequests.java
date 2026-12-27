package com.almonium.learning.book.controller;

import com.almonium.learning.book.service.LocalLibrary;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Refresh before the reader service opens its transaction, including when a shared link is opened directly. */
@Configuration(proxyBeanMethods = false)
@Profile("local")
@RequiredArgsConstructor
public class LocalLibraryRequests implements WebMvcConfigurer, HandlerInterceptor {
    private final LocalLibrary library;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this)
                .addPathPatterns(
                        "/books/**",
                        "/public/books/**",
                        "/public/library/**",
                        "/public/summaries/**",
                        "/public/summary-pages/**",
                        "/public/catalog/**",
                        "/ops/rights/**",
                        "/ops/demand/**",
                        "/ops/catalog/**");
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equals(request.getMethod())) return true;
        library.refresh();
        Object pattern = request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE);
        if (pattern instanceof String path
                && path.startsWith("/public/catalog/works/")
                && request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE) instanceof Map<?, ?> params
                && params.get("id") instanceof String id) {
            UUID work;
            try {
                work = UUID.fromString(id);
            } catch (IllegalArgumentException invalid) {
                return true;
            }
            library.work(work);
        }
        return true;
    }
}
