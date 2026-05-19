package com.example.gamestore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DesenvolvedoraRequestDTO(

        @NotBlank(message = "O nome da desenvolvedora precisa estar preenchido")
        String nome,

        @NotBlank(message = "O pais da desenvolvedora precisa estar preenchido")
        String pais,

        @NotNull(message = "O ano da desenvolvedora precisa estar preenchido")
        Integer anoFundacao

) {}
