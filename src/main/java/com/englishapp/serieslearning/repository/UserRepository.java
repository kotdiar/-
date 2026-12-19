package com.englishapp.serieslearning.repository;

import com.englishapp.serieslearning.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA сам напишет SQL-запрос для поиска по имени
    User findByUsername(String username);
}