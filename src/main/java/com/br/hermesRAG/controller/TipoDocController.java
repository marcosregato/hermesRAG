package com.br.hermesRAG.controller;

import java.util.List;

import com.br.hermesRAG.dto.TipoDocDTO;
import com.br.hermesRAG.service.TipoDocService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tipo-doc")
public class TipoDocController {

    private final TipoDocService service;

    public TipoDocController(TipoDocService service) {
        this.service = service;
    }

    @GetMapping
    public List<TipoDocDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public TipoDocDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TipoDocDTO criar(@RequestBody TipoDocDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    public TipoDocDTO atualizar(@PathVariable Long id, @RequestBody TipoDocDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
