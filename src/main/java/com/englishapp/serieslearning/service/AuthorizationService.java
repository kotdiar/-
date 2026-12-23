package com.englishapp.serieslearning.service;

import com.englishapp.serieslearning.dto.RegistrationDto;
import com.englishapp.serieslearning.entity.Token;
import com.englishapp.serieslearning.entity.User;
import com.englishapp.serieslearning.exception.BadRequestException;
import com.englishapp.serieslearning.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class AuthorizationService {


    @Autowired
    private UserRepository userRepository;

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


    private String generateToken() {
        return UUID.randomUUID().toString();
    }


    // TODO add method for authorization
    // for checking password equals: passwordEncoder.matches("input_password", "passwordHash"); -> true/false

}
