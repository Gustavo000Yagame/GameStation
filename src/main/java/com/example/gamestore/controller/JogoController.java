package com.example.gamestore.controller;

import com.example.gamestore.dto.JogoRequestDTO;
import com.example.gamestore.dto.JogoResponseDTO;
import com.example.gamestore.service.JogoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogo")
public class JogoController {

    private final JogoService jogoService;

    public JogoController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @GetMapping("/{id}/jogos")
    public List<JogoResponseDTO> listarJogos(@PathVariable Long id){
        return jogoService.listarJogosPorDesenvolvedora(id);
    }

    @PostMapping
    public JogoResponseDTO cadastrar(@RequestBody @Valid JogoRequestDTO dto){
        return jogoService.cadastrar(dto);
    }

}
