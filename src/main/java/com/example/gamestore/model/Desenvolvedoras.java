package com.example.gamestore.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Desenvolvedoras {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id

    private Long id;

    private String nome;

    private String pais;

    private Integer anoFundacao;

    @OneToMany(mappedBy = "desenvolvedoras")
    private List<Jogos> jogos;

}
