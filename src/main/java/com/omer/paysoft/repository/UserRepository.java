package com.omer.paysoft.repository;

import com.omer.paysoft.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA bu metot isminden arka planda "SELECT * FROM users WHERE email = ?" sorgusunu üretir
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}