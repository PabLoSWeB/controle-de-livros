package com.example.Controle.de.Livros.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Dados necessários para cadastro e atualização de livro")
public record LivroRequestDto(
    @NotBlank(message = "Título Obrigatório")
    
    @Schema(description = "Título do livro", example = "Clean Code", requiredMode = Schema.RequiredMode.REQUIRED)
    String titulo,
    
    @Schema(description = "Identidicação do autor", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    Long autorId,

    @Schema(description = "Status do livro", example = "false(disponível)")
    Boolean emprestado
) {}