package com.example.Controle.de.Livros.dto;

public record LivroResponseDto(
    String titulo,
    String autor,
    Boolean emprestado
){}