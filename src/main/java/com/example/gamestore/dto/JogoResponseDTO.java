package com.example.gamestore.dto;

public record JogoResponseDTO(

        Long idJogo,
        String tituloJogo,
        String generoJogo,
        Double precoJogo,
        String classificacaoIndicativa,
        String descricaoJogo,
        String desenvolvedora

) {}