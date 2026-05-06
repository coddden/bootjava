package ru.javaops.bootjava.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class WebSecurityConfig {

    @Bean
    public UserDetailsService users() {
        return new InMemoryUserDetailsManager(
                User.withUsername("user@gmail.com")
                        .password("{noop}password")
                        .roles("USER")
                        .build(),
                User.withUsername("admin@javaops.ru")
                        .password("{noop}admin")
                        .roles("USER", "ADMIN")
                        .build()
        );
    }
}