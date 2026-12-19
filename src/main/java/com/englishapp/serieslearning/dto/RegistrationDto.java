package com.englishapp.serieslearning.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;
import org.springframework.web.bind.annotation.RequestParam;

public record RegistrationDto (

        @Length(min = 5,  max = 15, message = "Username должен содержать от 5 до 15 сиволов")
        @NotBlank
        String username,

        @Email
        @NotBlank
        String email,
        Integer verificationCode,

        //@Pattern(regexp = "")
        @NotBlank
        @Length(min = 5,  max = 15)
        String password
)
{}
