package com.openlab.backend.service;

import com.openlab.backend.entity.User;
import com.openlab.backend.repository.UserRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    public record CreateUserRequest(@NotBlank String login, @NotBlank String password,
                                    String firstname, String lastname) {}

    public record UpdateUserRequest(String firstname, String lastname) {}

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User с ID " + id + " не найден"));
    }

    public User create(CreateUserRequest req) {
        if (repository.existsByLogin(req.login())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Пользователь с логином '" + req.login() + "' уже существует");
        }
        User user = new User();
        user.setLogin(req.login());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setFirstname(req.firstname());
        user.setLastname(req.lastname());
        return repository.save(user);
    }

    public User update(Long id, UpdateUserRequest req) {
        User user = findById(id);
        user.setFirstname(req.firstname());
        user.setLastname(req.lastname());
        return repository.save(user);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "User с ID " + id + " не найден");
        }
        repository.deleteById(id);
    }
}
