package com.example.Controle.de.Livros.exception;

public class LivroNaoEncontradoException extends RuntimeException{
    public LivroNaoEncontradoException (String mensagem){
        super(mensagem);
    }
}
