package com.br.hermesRAG.dto;

import jakarta.validation.constraints.NotBlank;

public class TipoDocDTO {
    @NotBlank
    private String nome;
    @NotBlank
    private String numDoc;

    // Construtores, getters e setters

    
}
