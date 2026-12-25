package com.englishapp.serieslearning.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.web.bind.annotation.RequestParam;

public record RegistrationDto (

        @NotBlank(message = "Введите логин")
//        @Pattern(regexp = "^[A-Za-z][A-Za-z0-9_]{4,14}$",
//                 message = "Username должен содержать 5-15 символов, начинаться с латинской буквы")
        String username,

        @NotBlank(message = "Введите email")
        @Email(message = "Некорректный email")
        String email,

        @NotNull(message = "Введите код подтверждения")
//        @Min(value = 100000, message = "Код должен состоять из 6 цифр")
//        @Max(value = 999999, message = "Код должен состоять из 6 цифр")
        Integer verificationCode,

        @NotBlank(message = "Введите пароль")
//        @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)\\S{5,20}$",
//                message = "Пароль должен содержать 5-20 символов, включая хотя бы одну цифру и латинскую букву")
        String password,

        @NotBlank(message = "Повторите пароль")
        String confirmPassword
)
{}