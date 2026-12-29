package com.almonium.config.security;

import static jakarta.ws.rs.HttpMethod.DELETE;
import static jakarta.ws.rs.HttpMethod.GET;
import static jakarta.ws.rs.HttpMethod.OPTIONS;
import static jakarta.ws.rs.HttpMethod.PATCH;
import static jakarta.ws.rs.HttpMethod.POST;
import static jakarta.ws.rs.HttpMethod.PUT;
import static jakarta.ws.rs.core.HttpHeaders.AUTHORIZATION;
import static jakarta.ws.rs.core.HttpHeaders.CACHE_CONTROL;
import static jakarta.ws.rs.core.HttpHeaders.CONTENT_TYPE;
import static lombok.AccessLevel.PRIVATE;
import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

import com.almonium.auth.firebase.filter.FirebaseSessionAuthenticationFilter;
import com.almonium.auth.firebase.security.FirebaseBearerToken;
import com.almonium.config.properties.AppProperties;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class WebSecurityConfig {
    FirebaseSessionAuthenticationFilter firebaseSessionAuthenticationFilter;
    AppProperties appProperties;

    private static final String[] PUBLIC_URL_PATTERNS = new String[] {
        // Swagger
        "/swagger-ui/**",
        "/v3/api-docs/**",
        // Public endpoints
        "/public/**",
        // Actuator
        "/actuator/health/**",
        "/actuator/info",
        // Scraped by Alloy over the Docker network; Traefik refuses it from outside the host.
        "/actuator/prometheus"
    };

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(appProperties.getWebDomain()));
        configuration.setAllowedOriginPatterns(appProperties.getCors().getAllowedOriginPatterns());
        configuration.setAllowedMethods(List.of(GET, POST, PUT, PATCH, DELETE, OPTIONS));
        configuration.setAllowedHeaders(
                List.of(CONTENT_TYPE, AUTHORIZATION, CACHE_CONTROL, "X-XSRF-TOKEN", "ngsw-bypass"));
        configuration.setAllowCredentials(true); // `withCredentials: true` won't work without this
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // The web clients share only credential-free reads of published artwork.
        if ("https://almonium.com".equals(appProperties.getWebDomain())) {
            CorsConfiguration artwork = new CorsConfiguration();
            artwork.setAllowedOrigins(List.of(appProperties.getWebDomain(), "https://staging.almonium.com"));
            artwork.setAllowedOriginPatterns(List.of(
                    "http://localhost:[*]",
                    "https://localhost:[*]",
                    "http://127.0.0.1:[*]",
                    "https://127.0.0.1:[*]",
                    "http://[::1]:[*]"));
            artwork.setAllowedMethods(List.of(GET));
            artwork.setAllowedHeaders(List.of("ngsw-bypass", CACHE_CONTROL));
            artwork.setAllowCredentials(false);
            source.registerCorsConfiguration("/public/covers", artwork);
            source.registerCorsConfiguration("/public/covers/{workSlug}/image", artwork);
        }
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public CsrfTokenRepository csrfTokenRepository() {
        CookieCsrfTokenRepository repository = CookieCsrfTokenRepository.withHttpOnlyFalse();
        repository.setCookieCustomizer(b -> {
            b.path("/");
            String host = URI.create(appProperties.getApiDomain()).getHost();
            if (host != null && !host.equalsIgnoreCase("localhost")) {
                b.domain("almonium.com");
                b.secure(true);
                b.sameSite("Lax");
            }
        });
        return repository;
    }

    @Bean
    public CsrfTokenRequestHandler csrfTokenRequestHandler() {
        CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
        requestHandler.setCsrfRequestAttributeName(null);
        return requestHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            Environment environment,
            CsrfTokenRepository csrfTokenRepository,
            CsrfTokenRequestHandler csrfTokenRequestHandler)
            throws Exception {

        // Reports, requests and their moderation stay local. Only the publisher may edit shared content.
        if (environment.matchesProfiles("staging", "local")) {
            http.authorizeHttpRequests(auth -> auth.requestMatchers(
                            HttpMethod.POST,
                            "/ops/catalog/import",
                            "/ops/demand/aliases",
                            "/ops/rights/overrides",
                            "/ops/rights/recompute")
                    .denyAll()
                    .requestMatchers(HttpMethod.DELETE, "/ops/rights/overrides/*")
                    .denyAll()
                    .requestMatchers(HttpMethod.PUT, "/ops/rights/works/*/catalog")
                    .denyAll());
        }
        return http.csrf(csrf -> csrf.csrfTokenRepository(csrfTokenRepository)
                        .csrfTokenRequestHandler(csrfTokenRequestHandler)
                        .ignoringRequestMatchers(
                                PathPatternRequestMatcher.withDefaults().matcher("/public/**"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/publications"),
                                PathPatternRequestMatcher.withDefaults()
                                        .matcher("/internal/books/publications/withdrawals"),
                                PathPatternRequestMatcher.withDefaults()
                                        .matcher("/internal/books/publications/rights-check"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/import-events"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/studio/discover-demand"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/sources/shape"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/factory/**"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/samples/requests"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/catalog/**"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/pitches"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/books/subjects"),
                                PathPatternRequestMatcher.withDefaults().matcher("/internal/covers/**"),
                                PathPatternRequestMatcher.withDefaults().matcher("/actuator/**"),
                                request -> FirebaseBearerToken.from(request).isPresent()))
                .cors(Customizer.withDefaults())
                .exceptionHandling((exception) ->
                        exception.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .authorizeHttpRequests(auth -> auth.requestMatchers(PUBLIC_URL_PATTERNS)
                        .permitAll()
                        .requestMatchers(
                                "/internal/books/publications",
                                "/internal/books/publications/withdrawals",
                                "/internal/books/publications/rights-check",
                                "/internal/books/import-events",
                                "/internal/studio/discover-demand",
                                "/internal/books/sources/shape",
                                "/internal/books/factory/**",
                                "/internal/books/samples/requests",
                                "/internal/books/catalog/**",
                                "/internal/books/pitches",
                                "/internal/books/subjects",
                                "/internal/covers/**")
                        .permitAll()
                        .requestMatchers("/auth/session", "/auth/session/logout")
                        .permitAll()
                        .requestMatchers("/ops/**")
                        .hasRole("ADMIN")
                        .anyRequest()
                        .authenticated())
                .sessionManagement(manager -> manager.sessionCreationPolicy(STATELESS))
                .formLogin(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .addFilterBefore(firebaseSessionAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
