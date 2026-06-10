package rdsavvy.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import rdsavvy.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}