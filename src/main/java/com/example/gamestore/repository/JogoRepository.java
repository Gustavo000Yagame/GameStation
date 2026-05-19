package com.example.gamestore.repository;

import com.example.gamestore.model.Jogos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JogoRepository extends JpaRepository<Jogos, Long> {
}
