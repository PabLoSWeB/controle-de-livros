package com.example.Controle.de.Livros.exception;

public class LivroNaoEmprestadoException extends RuntimeException{
    public LivroNaoEmprestadoException (String mensagem) {
        super(mensagem);
    }
}
