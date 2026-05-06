package com.food.moodtracker.config;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class ExceptionHandleFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException {

        try {
            filterChain.doFilter(request, response);
        } catch (ExpiredJwtException ex) {
            log.error("JWT token Expired: {}", ex.getMessage());
            sendErrorResponse(response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Token has expired");

        } catch (Exception ex) {
            log.error("Unexpected error in filter: {}", ex.getMessage());

            sendErrorResponse(response,
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unexpected Error!");
        }
    }

    private void sendErrorResponse(HttpServletResponse response,
                                   int status,
                                   String message) throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");

        String json = """
                {
                    "status": %d,
                    "error": "%s"
                }
                """.formatted(status, message);

        response.getWriter().write(json);
    }
}
