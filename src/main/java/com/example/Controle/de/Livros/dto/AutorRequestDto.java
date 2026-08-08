package com.example.Controle.de.Livros.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados para cadastro do autor")
public record AutorRequestDto(
    @NotBlank (message = "O nome é Obrigatório")
    
    @Schema(description = "Nome do Autor", example = "Machado de Assis", requiredMode = Schema.RequiredMode.REQUIRED)
    String nome

) {
    
}