package com.openlab.backend.context.authorization.service;

import com.openlab.backend.context.authorization.exception.LoginException;
import com.openlab.backend.context.authorization.request.LoginRequest;
import com.openlab.backend.context.authorization.response.AuthResponse;
import com.openlab.backend.entity.User;
import com.openlab.backend.repository.UserRepository;
import com.openlab.backend.service.JwtService;
import org.springframework.security.core.token.Sha512DigestUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public final class LoginService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse run(LoginRequest request) {
        // Ищем пользователя по логину
        User user = userRepository.findByLogin(request.getLogin());

        // если пользователя нет
        if (user == null) {
            throw new LoginException("Не верный логин или пароль");
        }

        // если не совпадает пароль
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            // сбрасываем refresh-токен
            user.setRefresh(null);
            user.setRefreshExpirationAt(null);
            userRepository.save(user);
            throw new LoginException("Не верный логин или пароль");
        }

        // генерируем access-токен
        String access = jwtService.ensure(user);
        // формируем refresh-токен
        LocalDateTime now = LocalDateTime.now();

        String refresh = Sha512DigestUtils.shaHex(now.format(DateTimeFormatter.ISO_LOCAL_TIME) + "::" + user.getPassword());

        user.setRefresh(refresh);
        //TODO: кол-во дней унести в конфиг
        user.setRefreshExpirationAt(now.plusDays(1));
        userRepository.save(user);

        //TODO: Добавить отзыв access токенов.
        //например, хранить токен в redis

        // формируем ответ
        AuthResponse response = new AuthResponse();
        response.setAccess(access);
        response.setRefresh(refresh);

        // возвращаем ответ
        return response;
    }
}
