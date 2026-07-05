package com.example.applied.jobad.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        RateLimitRule rule = getRuleFor(request);

        if (rule == null) {
            filterChain.doFilter(request, response);
            return;
        }

        String clientIp = getClientIp(request);
        String key = rule.name() + ":" + clientIp;

        Bucket bucket = buckets.computeIfAbsent(
                key,
                ignored -> new Bucket(
                        rule.maxRequests(),
                        Instant.now().plusSeconds(rule.windowSeconds())
                )
        );

        synchronized (bucket) {
            Instant now = Instant.now();

            if (now.isAfter(bucket.resetAt())) {
                bucket.reset(
                        rule.maxRequests(),
                        now.plusSeconds(rule.windowSeconds())
                );
            }

            if (bucket.remainingRequests() <= 0) {
                response.setStatus(429);
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.getWriter().write("""
                        {
                          "code": "RATE_LIMIT_EXCEEDED",
                          "message": "Too many requests. Please try again later."
                        }
                        """);
                return;
            }

            bucket.consume();
        }

        filterChain.doFilter(request, response);
    }

    private RateLimitRule getRuleFor(HttpServletRequest request) {
        String path = request.getRequestURI();
        String method = request.getMethod();

        if (HttpMethod.OPTIONS.matches(method)) {
            return null;
        }

        if (HttpMethod.POST.matches(method) && path.equals("/api/auth/login")) {
            return new RateLimitRule("login", 5, 60);
        }

        if (HttpMethod.POST.matches(method) && path.equals("/api/job-ads/import")) {
            return new RateLimitRule("job-import", 5, 60);
        }
        if (HttpMethod.GET.matches(method) && path.equals("/api/job-ads/rateLimitTest")){
            return new RateLimitRule("ratelimittest", 10, 60);
        }

        return null;
    }

    private String getClientIp(HttpServletRequest request) {
        String forwardedFor = request.getHeader("X-Forwarded-For");

        if (forwardedFor != null && !forwardedFor.isBlank()) {
            return forwardedFor.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }

    private record RateLimitRule(
            String name,
            int maxRequests,
            int windowSeconds
    ) {
    }

    private static class Bucket {
        private int remainingRequests;
        private Instant resetAt;

        Bucket(int remainingRequests, Instant resetAt) {
            this.remainingRequests = remainingRequests;
            this.resetAt = resetAt;
        }

        int remainingRequests() {
            return remainingRequests;
        }

        Instant resetAt() {
            return resetAt;
        }

        void consume() {
            remainingRequests--;
        }

        void reset(int maxRequests, Instant newResetAt) {
            this.remainingRequests = maxRequests;
            this.resetAt = newResetAt;
        }
    }
}