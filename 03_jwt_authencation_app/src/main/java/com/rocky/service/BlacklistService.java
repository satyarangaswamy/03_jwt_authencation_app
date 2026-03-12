package com.rocky.service;

import com.rocky.entity.TokenBlacklist;
import com.rocky.repository.TokenBlacklistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BlacklistService {

    private final TokenBlacklistRepository repository;

    public void blacklist(String token) {

        TokenBlacklist blacklist = new TokenBlacklist();

        blacklist.setToken(token);
        blacklist.setExpiryDate(LocalDateTime.now().plusMinutes(15));

        repository.save(blacklist);
    }

    public boolean isBlacklisted(String token) {
        return repository.existsByToken(token);
    }
}