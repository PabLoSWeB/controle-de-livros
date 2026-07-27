package com.example.Controle.de.Livros.dto;

import jakarta.validation.constraints.NotBlank;

public record LivroRequestDto(
    @NotBlank(message = "Título Obrigatório")
    String titulo,

    @NotBlank(message = "O autor é Obrigatório")
    String autor,

    Boolean emprestado
) {}