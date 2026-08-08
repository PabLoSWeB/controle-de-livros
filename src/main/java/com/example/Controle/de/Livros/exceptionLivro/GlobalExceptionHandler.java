package com.example.Controle.de.Livros.exceptionLivro;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler (LivroEmprestadoException.class)

public ResponseEntity<Object> handleLivroEmprestadoException (LivroEmprestadoException ex){
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", LocalDateTime.now());
    body.put("status", HttpStatus.CONFLICT.value());
    body.put("error", "Livro já emprestado.");
    body.put("message", ex.getMessage());
    return new ResponseEntity<>(body, HttpStatus.CONFLICT);
}

@ExceptionHandler (LivroNaoEmprestadoException.class)
public ResponseEntity <Object> handleLivroNaoEmprestadoException (LivroNaoEmprestadoException ex){
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", LocalDateTime.now());
    body.put("status", HttpStatus.CONFLICT.value());
    body.put("error", "O Livro foi devolvido.");
    body.put("message", ex.getMessage());
    return new ResponseEntity<>(body, HttpStatus.CONFLICT);
}

@ExceptionHandler (LivroNaoEncontradoException.class)
public ResponseEntity<Object> handleLivroNaoEncontradoException (LivroNaoEncontradoException ex){
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", LocalDateTime.now());
    body.put("status", HttpStatus.NOT_FOUND.value());
    body.put("error", "O livro procurado não foi encontrado.");
    body.put("message", ex.getMessage());
    return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
}

@ExceptionHandler (Exception.class)
public ResponseEntity<Object> handleExceptionGeneric (Exception ex) {
    Map <String, Object> body = new LinkedHashMap<>();
    body.put("timestamp", LocalDateTime.now());
    body.put("status", HttpStatus.INTERNAL_SERVER_ERROR);
    body.put("error", "Erro Interno do Servidor");
    body.put("message", ex.getMessage());
    return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
}
}
