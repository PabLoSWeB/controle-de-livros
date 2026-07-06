package com.example.Controle.de.Livros.exception;

public class LivroEmprestadoException extends RuntimeException{
    public LivroEmprestadoException (String mensagem) {
        super(mensagem);
    }
}
