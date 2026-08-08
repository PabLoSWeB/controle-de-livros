package com.example.Controle.de.Livros.exceptionAutor;

public class AutorNaoEncontrado extends RuntimeException{
    public AutorNaoEncontrado (String mensagem){
        super(mensagem);
    }
}
