package com.openlab.backend.repository;

import com.openlab.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByLogin(String login);
    User findByRefresh(String refresh);
    boolean existsByLogin(String login);
}
