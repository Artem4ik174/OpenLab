package com.openlab.backend.context.authorization.service;

import com.openlab.backend.entity.User;
import com.openlab.backend.repository.UserRepository;
import com.openlab.backend.service.IdentityService;
import org.springframework.stereotype.Service;

@Service
public final class LogoutService {

    private final IdentityService identityService;
    private final UserRepository userRepository;

    public LogoutService(IdentityService identityService, UserRepository userRepository) {
        this.identityService = identityService;
        this.userRepository = userRepository;
    }

    public void run() {
        User user = identityService.getUser();
        user.setRefresh(null);
        user.setRefreshExpirationAt(null);
        userRepository.save(user);
    }
}
