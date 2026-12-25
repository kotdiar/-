package com.englishapp.serieslearning.service;

import com.englishapp.serieslearning.dto.RegistrationDto;
import com.englishapp.serieslearning.entity.Token;
import com.englishapp.serieslearning.entity.User;
import com.englishapp.serieslearning.exception.BadRequestException;
import com.englishapp.serieslearning.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.englishapp.serieslearning.dto.LoginDto;
import com.englishapp.serieslearning.repository.TokenRepository;

import java.util.Set;
import java.util.UUID;

@Service
public class AuthorizationService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerUser(RegistrationDto  registrationDto) {

        if(!registrationDto.password().equals(registrationDto.confirmPassword()))
            throw new BadRequestException("Пароли не совпадают");
        if( userRepository.existsByUsername(registrationDto.username()) )
            throw new BadRequestException("Этот логин уже занят");
        if (userRepository.existsByEmail(registrationDto.email()))
            throw new BadRequestException("Эта почта уже используется");



        User user = new User();
        user.setUsername(registrationDto.username());
        user.setPasswordHash(passwordEncoder.encode(registrationDto.password()));
        user.setEmail(registrationDto.email());

        Token token = new Token();
        String tokenValue = generateToken();

        token.setValue(tokenValue);

        token.setUser(user);
        user.setTokens(Set.of(token));

        userRepository.save(user);


        return tokenValue;
    }

    public String authenticate(LoginDto loginDto) {
        User user = userRepository.findByUsername(loginDto.username())
                .orElseThrow(() -> new BadRequestException("Неверный логин или пароль"));

        if (!passwordEncoder.matches(loginDto.password(), user.getPasswordHash()))
            throw new BadRequestException("Неверный логин или пароль");

        Token token = new Token();
        token.setValue(generateToken());
        token.setUser(user);
        tokenRepository.save(token);

        return token.getValue();
    }

    public void logout(String tokenValue) {
        tokenRepository.findByValue(tokenValue).ifPresent(tokenRepository::delete);
    }
    private String generateToken() {
        return UUID.randomUUID().toString();
    }

}
