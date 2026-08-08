package com.example.Controle.de.Livros.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados retornado")
public record LivroResponseDto(
    @Schema(description = "Identificação do livro", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
    Long id,

    @Schema(description = "Título do livro", example = "Java Efetivo", requiredMode = Schema.RequiredMode.REQUIRED)
    String titulo,
    
    @Schema(description = "Autor do livro", example = "Robert Martin")
    AutorResponseDto autor,

    @Schema(description = "Status do livro", example = "Emprestado(true)")
    Boolean emprestado
){}