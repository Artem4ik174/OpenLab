package com.openlab.backend.context.authorization.service;

import com.openlab.backend.context.authorization.exception.LoginException;
import com.openlab.backend.context.authorization.request.RefreshRequest;
import com.openlab.backend.context.authorization.response.AuthResponse;
import com.openlab.backend.entity.User;
import com.openlab.backend.repository.UserRepository;
import com.openlab.backend.service.JwtService;
import org.springframework.security.core.token.Sha512DigestUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public final class RefreshService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public RefreshService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public AuthResponse run(RefreshRequest request) {
        User user = userRepository.findByRefresh(request.getRefresh());

        if (user == null) {
            throw new LoginException("Недействительный refresh-токен");
        }

        if (user.getRefreshExpirationAt().isBefore(LocalDateTime.now())) {
            user.setRefresh(null);
            user.setRefreshExpirationAt(null);
            userRepository.save(user);
            throw new LoginException("Refresh-токен истёк");
        }

        String access = jwtService.ensure(user);

        LocalDateTime now = LocalDateTime.now();
        String refresh = Sha512DigestUtils.shaHex(now.format(DateTimeFormatter.ISO_LOCAL_TIME) + "::" + user.getPassword());

        user.setRefresh(refresh);
        //TODO: кол-во дней унести в конфиг
        user.setRefreshExpirationAt(now.plusDays(1));
        userRepository.save(user);

        AuthResponse response = new AuthResponse();
        response.setAccess(access);
        response.setRefresh(refresh);
        return response;
    }
}
