package com.pharmacy.repository;

import com.pharmacy.entity.user;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<user, Integer> {
    user findByUsername(String username);
}
