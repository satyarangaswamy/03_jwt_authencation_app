package com.rocky.repository;

import com.rocky.entity.TokenBlacklist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklist,Long>{

    boolean existsByToken(String token);

}