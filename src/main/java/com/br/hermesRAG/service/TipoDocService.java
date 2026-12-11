package com.br.hermesRAG.service;

import java.util.List;

import com.br.hermesRAG.domain.TipoDoc;
import com.br.hermesRAG.dto.TipoDocDTO;
import com.br.hermesRAG.repository.TipoDocRepository;
import org.springframework.stereotype.Service;

@Service
public class TipoDocService {

    private final TipoDocRepository repository;

    public TipoDocService(TipoDocRepository repository) {
        this.repository = repository;
    }

    public List<TipoDocDTO> listar() {
        return repository.findAll().stream()
                .map(this::paraDTO)
                .toList();
    }

    public TipoDocDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::paraDTO)
                .orElseThrow(() -> new RuntimeException("Tipo de documento não encontrado: " + id));
    }

    public TipoDocDTO criar(TipoDocDTO dto) {
        TipoDoc tipoDoc = new TipoDoc(dto.getNome(), dto.getDescricao());
        return paraDTO(repository.save(tipoDoc));
    }

    public TipoDocDTO atualizar(Long id, TipoDocDTO dto) {
        TipoDoc tipoDoc = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de documento não encontrado: " + id));

        tipoDoc.setNome(dto.getNome());
        tipoDoc.setDescricao(dto.getDescricao());
        return paraDTO(repository.save(tipoDoc));
    }

    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Tipo de documento não encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private TipoDocDTO paraDTO(TipoDoc tipoDoc) {
        return new TipoDocDTO(
                tipoDoc.getId(),
                tipoDoc.getNome(),
                tipoDoc.getDescricao());
    }
}
