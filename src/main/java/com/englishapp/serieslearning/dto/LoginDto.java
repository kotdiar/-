package com.englishapp.serieslearning.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDto(

        @NotBlank(message = "Введите логин")
        String username,

        @NotBlank(message = "Введите пароль")
        String password
) { }
