package com.example.Controle.de.Livros.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Controle.de.Livros.model.Livros;

public interface LivroRepository extends JpaRepository<Livros, Long>{
    
    List<Livros> findByTituloContainingIgnoreCase (String Titulo);
    List<Livros> findByEmprestadoTrue();
    List<Livros> findByEmprestadoFalse();
    
    
}
