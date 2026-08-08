package com.example.Controle.de.Livros.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornado(autor)")
public record AutorResponseDto(
    @Schema(description = "Identificação do autor", example = "1")
    Long id,
    
    @Schema(description = "Nome do autor", example = "Joshua Bloch")
    String nome
) {

    
    
}
