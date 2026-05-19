package com.example.gamestore.service;

import com.example.gamestore.dto.DesenvolvedoraRequestDTO;
import com.example.gamestore.dto.DesenvolvedoraResponseDTO;
import com.example.gamestore.dto.JogoRequestDTO;
import com.example.gamestore.dto.JogoResponseDTO;
import com.example.gamestore.model.Desenvolvedoras;
import com.example.gamestore.model.Jogos;
import com.example.gamestore.repository.DesenvolvedoraRepository;
import com.example.gamestore.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    private final DesenvolvedoraRepository desenvolvedoraRepository;

    public JogoService(JogoRepository jogoRepository, DesenvolvedoraRepository desenvolvedoraRepository) {
        this.jogoRepository = jogoRepository;
        this.desenvolvedoraRepository = desenvolvedoraRepository;
    }

    public JogoResponseDTO cadastrar(JogoRequestDTO dto){

        Desenvolvedoras desenvolvedora = desenvolvedoraRepository
                .findById(dto.desenvolvedoraId())
                .orElseThrow(() -> new RuntimeException(
                        "Desenvolvedora não encontrada!"
                ));

        Jogos jogo = new Jogos();

        jogo.setTituloJogo(dto.tituloJogo());
        jogo.setGeneroJogo(dto.generoJogo());
        jogo.setPrecoJogo(dto.precoJogo());
        jogo.setClassificacaoIndicativa(dto.classificacaoIndicativa());
        jogo.setDescricaoJogo(dto.descricaoJogo());

        jogo.setDesenvolvedoras(desenvolvedora);

        Jogos jogoSalvo = jogoRepository.save(jogo);

        return new JogoResponseDTO(
                jogoSalvo.getIdJogo(),
                jogoSalvo.getTituloJogo(),
                jogoSalvo.getGeneroJogo(),
                jogoSalvo.getPrecoJogo(),
                jogoSalvo.getClassificacaoIndicativa(),
                jogoSalvo.getDescricaoJogo(),
                jogoSalvo.getDesenvolvedoras().getNome()
        );
    }
    public List<JogoResponseDTO> listarJogosPorDesenvolvedora(Long id){

        Desenvolvedoras desenvolvedora = desenvolvedoraRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Desenvolvedora não encontrada!"
                ));

        return desenvolvedora.getJogos()
                .stream()
                .map(jogo -> new JogoResponseDTO(
                        jogo.getIdJogo(),
                        jogo.getTituloJogo(),
                        jogo.getGeneroJogo(),
                        jogo.getPrecoJogo(),
                        jogo.getClassificacaoIndicativa(),
                        jogo.getDescricaoJogo(),
                        jogo.getDesenvolvedoras().getNome()
                ))
                .toList();
    }
}