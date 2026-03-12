package com.rocky.security;

import com.rocky.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        var user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        var authorities = user.getRoles()
                .stream()
                .map(r->new org.springframework.security.core.authority.SimpleGrantedAuthority(r.getRoleName()))
                .toList();

        return new CustomUserDetails(
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }

}