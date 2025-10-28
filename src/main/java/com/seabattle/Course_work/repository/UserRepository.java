package com.seabattle.Course_work.repository;

import com.seabattle.Course_work.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByLogin(String login);
}
