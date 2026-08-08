package com.example.Controle.de.Livros.repository;



import org.springframework.data.jpa.repository.JpaRepository;


import com.example.Controle.de.Livros.model.Autor;
import java.util.List;


public interface AutorRepository extends JpaRepository <Autor, Long>{
    List<Autor> findByNomeContainingIgnoreCase(String nome);
}
