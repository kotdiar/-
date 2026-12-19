package com.englishapp.serieslearning.repository;

import com.englishapp.serieslearning.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TokenRepository extends JpaRepository<Token, UUID> {

    Optional<Token> findByValue(String value);
}
