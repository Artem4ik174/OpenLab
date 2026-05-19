package com.openlab.backend.service;

import com.openlab.backend.entity.User;
import com.openlab.backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
public final class IdentityService {

    private final UserRepository userRepository;

    public IdentityService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        Object authPrincipal = auth.getPrincipal();

        if (authPrincipal instanceof String) {
            try {
                Long userId = Long.parseLong((String) authPrincipal);

                return userRepository.findById(userId)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
            } catch (NumberFormatException e) {
                // TODO: писать лог!
            }
        }

        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
}
