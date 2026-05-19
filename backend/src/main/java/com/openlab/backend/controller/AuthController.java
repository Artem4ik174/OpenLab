package com.openlab.backend.controller;

import com.openlab.backend.context.authorization.exception.LoginException;
import com.openlab.backend.context.authorization.request.LoginRequest;
import com.openlab.backend.context.authorization.request.RefreshRequest;
import com.openlab.backend.context.authorization.response.IdentityResponse;
import com.openlab.backend.context.authorization.response.AuthResponse;
import com.openlab.backend.context.authorization.service.LoginService;
import com.openlab.backend.context.authorization.service.LogoutService;
import com.openlab.backend.context.authorization.service.RefreshService;
import com.openlab.backend.context.authorization.service.WhoamiService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
class AuthController {

    private final LoginService loginService;
    private final LogoutService logoutService;
    private final RefreshService refreshService;
    private final WhoamiService whoamiService;

    public AuthController(
            LoginService loginService,
            LogoutService logoutService,
            RefreshService refreshService,
            WhoamiService whoamiService
    ) {
        this.loginService = loginService;
        this.logoutService = logoutService;
        this.refreshService = refreshService;
        this.whoamiService = whoamiService;
    }

    @PostMapping
    public AuthResponse login(@RequestBody LoginRequest request) {
        try {
            return loginService.run(request);
        } catch (LoginException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout() {
        logoutService.run();
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest request) {
        try {
            return refreshService.run(request);
        } catch (LoginException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, e.getMessage());
        }
    }

    @GetMapping("/whoami")
    public IdentityResponse whoami() {
        return whoamiService.run();
    }
}
