package com.example.Controle.de.Livros.exceptionLivro;

public class LivroNaoEmprestadoException extends RuntimeException{
    public LivroNaoEmprestadoException (String mensagem) {
        super(mensagem);
    }
}
