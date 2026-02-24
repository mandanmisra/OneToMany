package org.spring.example.onetomany2.repository;

import org.spring.example.onetomany2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
