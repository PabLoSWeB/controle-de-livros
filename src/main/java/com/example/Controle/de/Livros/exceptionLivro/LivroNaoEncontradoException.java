package com.example.Controle.de.Livros.exceptionLivro;

public class LivroNaoEncontradoException extends RuntimeException{
    public LivroNaoEncontradoException (String mensagem){
        super(mensagem);
    }
}
