package com.example.gamestore.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Jogos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id

    private Long idJogo;

    private String tituloJogo;

    private String generoJogo;

    private Double precoJogo;

    private String classificacaoIndicativa;

    private String descricaoJogo;

    @ManyToOne
    @JoinColumn(name = "desenvolvedora_id")
    private Desenvolvedoras desenvolvedoras;

    public Jogos(){
    }
}
