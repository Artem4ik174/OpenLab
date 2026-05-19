package com.openlab.backend.context.authorization.service;

import com.openlab.backend.context.authorization.response.IdentityResponse;
import com.openlab.backend.entity.User;
import com.openlab.backend.service.IdentityService;
import org.springframework.stereotype.Service;

@Service
public final class WhoamiService {

    private final IdentityService identityService;

    public WhoamiService(IdentityService identityService) {
        this.identityService = identityService;
    }

    public IdentityResponse run() {
        User user = identityService.getUser();

        return IdentityResponse.fromUser(user);
    }
}
