package com.rocky.config;

import com.rocky.security.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final AccessTokenFilter accessTokenFilter;
    private final CustomAuthenticationSuccessHandler authenticationSuccessHandler;
    private final CustomAuthenticationFailureHandler authenticationFailureHandler;
    private final CustomLogoutSuccessHandler logoutSuccessHandler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                    DaoAuthenticationProvider provider) throws Exception {

        http.authenticationProvider(provider)

                .authorizeHttpRequests(auth->auth

                        .requestMatchers("/login","/access-denied", "/logout-success", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/token/**").permitAll()
                        .requestMatchers("/api/admin/**", "/admin", "/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/user/**", "/home", "/home/**").hasAnyRole("ADMIN","USER")
                        .anyRequest().authenticated()
                )

                .formLogin(form->form
                        .loginPage("/login")
                        .successHandler(authenticationSuccessHandler)
                        .failureHandler(authenticationFailureHandler)
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(logoutSuccessHandler)
                )

                .exceptionHandling(ex->ex
                        .accessDeniedPage("/access-denied")
                );

        http.addFilterBefore(accessTokenFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }

}