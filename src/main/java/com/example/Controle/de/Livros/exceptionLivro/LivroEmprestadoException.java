package com.example.Controle.de.Livros.exceptionLivro;

public class LivroEmprestadoException extends RuntimeException{
    public LivroEmprestadoException (String mensagem) {
        super(mensagem);
    }
}
