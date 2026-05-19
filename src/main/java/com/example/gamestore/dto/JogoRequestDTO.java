package com.example.gamestore.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record JogoRequestDTO(

        @NotNull(message = "id necessario!")
        Long desenvolvedoraId,

        @NotBlank(message = "O titulo e necessario!!")
        String tituloJogo,

        @NotBlank(message = "O genero e obrigatorio")
        String generoJogo,

        @DecimalMin(value = "20.0", message = "O valor minimo e de 20 reais!")
        @DecimalMax(value = "500.0", message = "O valor maximo e de 500 reais!")
        Double precoJogo,

        @NotBlank(message = "Clissificacao indicativa invalida!")
        String classificacaoIndicativa,

        @NotBlank(message = "A descricao do Jogo nao pode ficar vazia!")
        String descricaoJogo


) {}
