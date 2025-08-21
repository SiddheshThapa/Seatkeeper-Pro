package com.seatkeeper.config;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;
import java.time.Duration;


@Component
public class RateLimitFilter extends OncePerRequestFilter {
    private final StringRedisTemplate redis;
    @Value("${app.ratelimit.window-seconds}")
    private int window;
    @Value("${app.ratelimit.limit-per-ip}")
    private int limit;


    public RateLimitFilter(StringRedisTemplate redis) { this.redis = redis; }


    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return !path.startsWith("/api/reservations");
    }


    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String ip = req.getRemoteAddr();
        String key = "rl:" + ip;


        Long count = redis.opsForValue().increment(key);
        if (count != null && count == 1) {
            redis.expire(key, Duration.ofSeconds(window));
        }
        if (count != null && count > limit) {
            res.setStatus(429);
            res.getWriter().write("Rate limit exceeded. Try later.");
            return;
        }
        chain.doFilter(req, res);
    }
}