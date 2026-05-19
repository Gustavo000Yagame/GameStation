package com.example.gamestore.service;

import com.example.gamestore.dto.DesenvolvedoraRequestDTO;
import com.example.gamestore.dto.DesenvolvedoraResponseDTO;
import com.example.gamestore.model.Desenvolvedoras;
import com.example.gamestore.repository.DesenvolvedoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesenvolvedoraService {

    private final DesenvolvedoraRepository desenvolvedoraRepository;

    public DesenvolvedoraService(DesenvolvedoraRepository desenvolvedoraRepository) {
        this.desenvolvedoraRepository = desenvolvedoraRepository;
    }

    public DesenvolvedoraResponseDTO salvar(DesenvolvedoraRequestDTO dto) {
        Desenvolvedoras desenvolvedoras = toEntity(dto);
        Desenvolvedoras salvo = desenvolvedoraRepository.save(desenvolvedoras);
        return toResponseDTO(salvo);
    }

    public List<DesenvolvedoraResponseDTO> listarDesenvolvedores() {
        return desenvolvedoraRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public DesenvolvedoraResponseDTO buscarPorId(Long id) {
        Desenvolvedoras desenvolvedoras = desenvolvedoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Desenvolvedora nao encontrada"));
        return toResponseDTO(desenvolvedoras);
    }

    public void deletarDev(Long id) {
        Desenvolvedoras desenvolvedoras = desenvolvedoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nao foi possivel deletar desenvolvedoro(a) nao encontrado!"));
        desenvolvedoraRepository.delete(desenvolvedoras);
    }

    private Desenvolvedoras toEntity(DesenvolvedoraRequestDTO dto) {
        Desenvolvedoras desenvolvedoras = new Desenvolvedoras();
        desenvolvedoras.setNome(dto.nome());
        desenvolvedoras.setPais(dto.pais());
        desenvolvedoras.setAnoFundacao(dto.anoFundacao());
        return desenvolvedoras;
    }

    private DesenvolvedoraResponseDTO toResponseDTO(Desenvolvedoras desenvolvedoras) {
        return new DesenvolvedoraResponseDTO(
                desenvolvedoras.getId(),
                desenvolvedoras.getNome(),
                desenvolvedoras.getPais(),
                desenvolvedoras.getAnoFundacao()
        );
    }

        public DesenvolvedoraResponseDTO atualizar(Long id, DesenvolvedoraRequestDTO dto){
            Desenvolvedoras desenvolvedoras = desenvolvedoraRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Nao foi possivel atualizar Desenvolvendora nao encontrada"));

            desenvolvedoras.setNome(dto.nome());
            desenvolvedoras.setPais(dto.pais());
            desenvolvedoras.setAnoFundacao(dto.anoFundacao());

            Desenvolvedoras att = desenvolvedoraRepository.save(desenvolvedoras);

            return new DesenvolvedoraResponseDTO(
                    att.getId(),
                    att.getNome(),
                    att.getPais(),
                    att.getAnoFundacao()
            );
    }
}
