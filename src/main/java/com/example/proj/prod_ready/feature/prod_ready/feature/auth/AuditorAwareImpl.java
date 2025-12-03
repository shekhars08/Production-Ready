package com.example.proj.prod_ready.feature.prod_ready.feature.auth;

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        // get the security context
        // get the Authentication
        // get the principle
        // get the username
        return Optional.of("Shekhar Sharma");
    }
}
