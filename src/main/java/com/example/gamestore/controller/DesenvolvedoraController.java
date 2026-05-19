package com.example.gamestore.controller;

import com.example.gamestore.dto.DesenvolvedoraRequestDTO;
import com.example.gamestore.dto.DesenvolvedoraResponseDTO;
import com.example.gamestore.model.Desenvolvedoras;
import com.example.gamestore.service.DesenvolvedoraService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/desenvolvedores")
public class DesenvolvedoraController {

    private final DesenvolvedoraService desenvolvedoraService;

    public DesenvolvedoraController(DesenvolvedoraService desenvolvedoraService) {
        this.desenvolvedoraService = desenvolvedoraService;
    }


    @GetMapping
    public List<DesenvolvedoraResponseDTO> listar(){
        return desenvolvedoraService.listarDesenvolvedores();
    }

    @GetMapping("/{id}")
    public DesenvolvedoraResponseDTO buscarPorId(@PathVariable Long id){
        return desenvolvedoraService.buscarPorId(id);
    }

    @PostMapping
    public DesenvolvedoraResponseDTO cadastrar(@RequestBody @Valid DesenvolvedoraRequestDTO dto){
        return desenvolvedoraService.salvar(dto);
    }

    @DeleteMapping("/{id}")
    public void deletarDev(@PathVariable Long id){
        desenvolvedoraService.deletarDev(id);
    }

    @PutMapping("/{id}")
    public DesenvolvedoraResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid DesenvolvedoraRequestDTO dto){
        return desenvolvedoraService.atualizar(id, dto);
    }
}
