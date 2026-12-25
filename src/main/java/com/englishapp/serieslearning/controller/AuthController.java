
package com.englishapp.serieslearning.controller;

import com.englishapp.serieslearning.dto.LoginDto;
import com.englishapp.serieslearning.dto.RegistrationDto;
import com.englishapp.serieslearning.service.AuthorizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@Controller
@RequiredArgsConstructor
public class AuthController {


    @Autowired
    private AuthorizationService  authorizationService;

    @Value("${token.expiration}")
    private Long tokenExpiration;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody @Valid RegistrationDto registrationDto) {

        String token = authorizationService.registerUser(registrationDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE, generateToken(token).toString())
                .body("redirect:/register");
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody @Valid LoginDto loginDto) {
        String token = authorizationService.authenticate(loginDto);

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, generateToken(token).toString())
                .body("ok");
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logoutUser(@CookieValue(name = "Authorization", required = false) String token) {
        if (token != null) {
            authorizationService.logout(token);
        }

        ResponseCookie expiredCookie = ResponseCookie.from("Authorization", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, expiredCookie.toString())
                .body("ok");
    }


    private ResponseCookie generateToken(String token) {
        return ResponseCookie.from("Authorization", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ofMillis(tokenExpiration))
                .sameSite("Lax")
                .build();
    }

}
