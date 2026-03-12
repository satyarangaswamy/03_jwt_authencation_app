package com.rocky.controller;

import com.rocky.security.JwtService;
import com.rocky.service.RefreshTokenService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller for handling token refresh requests.
 */
@RestController
@RequestMapping("/token")
@RequiredArgsConstructor
public class TokenController {

    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;

    /**
     * Flag to indicate whether the cookie should be secure (HTTPS) or not.
     */
    @Value("${app.cookie.secure:false}")
    private boolean secureCookie;

    /**
     * Refreshes the access token using the provided refresh token.
     *
     * @param request  the HTTP request
     * @param response the HTTP response
     * @return a map containing the refreshed access token
     */
    @PostMapping("/refresh")
    public Map<String, String> refreshToken(HttpServletRequest request, HttpServletResponse response) {

        // Extract the refresh token from the cookie
        String refreshToken = extractCookie(request, "refresh_token");
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new RuntimeException("Refresh token cookie missing");
        }

        // Verify the refresh token
        var token = refreshTokenService.verify(refreshToken);

        // Generate a new access token
        String accessToken = jwtService.generateToken(token.getUser().getUsername());

        // Create a response cookie for the access token
        ResponseCookie accessCookie = ResponseCookie.from("access_token", accessToken)
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Strict")
                .path("/")
                .maxAge(900)
                .build();

        // Add the response cookie to the HTTP response
        response.addHeader("Set-Cookie", accessCookie.toString());

        // Return a success message
        return Map.of("message", "Access token refreshed");
    }

    /**
     * Extracts a cookie value from the HTTP request.
     *
     * @param request the HTTP request
     * @param name    the name of the cookie to extract
     * @return the value of the cookie, or null if not found
     */
    private String extractCookie(HttpServletRequest request, String name) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }
}