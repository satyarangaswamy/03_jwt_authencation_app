package com.rocky.service;

import com.rocky.entity.RefreshToken;
import com.rocky.repository.RefreshTokenRepository;
import com.rocky.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;
    private final UserRepository userRepository;

    public RefreshToken create(String username) {

        var user = userRepository.findByUsername(username).orElseThrow();

        RefreshToken token = new RefreshToken();

        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(LocalDateTime.now().plusDays(7));

        return repository.save(token);
    }

    public RefreshToken verify(String token) {

        var refresh = repository.findByToken(token).orElseThrow();

        if (refresh.getExpiryDate().isBefore(LocalDateTime.now())) {
            repository.delete(refresh);
            throw new RuntimeException("Refresh token expired");
        }

        return refresh;
    }
}