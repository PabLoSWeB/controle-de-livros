package com.example.Controle.de.Livros.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Controle.de.Livros.dto.AutorRequestDto;
import com.example.Controle.de.Livros.dto.AutorResponseDto;
import com.example.Controle.de.Livros.exceptionAutor.AutorNaoEncontrado;
import com.example.Controle.de.Livros.model.Autor;
import com.example.Controle.de.Livros.repository.AutorRepository;

@Service
public class AutorService {
   
    private final AutorRepository autorRepository;

    public AutorService (AutorRepository autorRepository){
        this.autorRepository = autorRepository;
    }

    private Autor buscarAutor(Long id) {
        return autorRepository.findById(id)
       .orElseThrow(() -> new AutorNaoEncontrado("Autor com id "+id+" não encontrado"));
        
    }

    private AutorResponseDto converterParaDto (Autor autor) {
        return new AutorResponseDto(
            autor.getId(),
            autor.getNome()
        );
    }

    public AutorResponseDto salvar (AutorRequestDto dto){
        Autor autor = new Autor();

        autor.setNome(dto.nome());
        
        autorRepository.save(autor);
        
        return converterParaDto(autor);

         
    }
    public List<AutorResponseDto> listar () {
        return autorRepository.findAll().stream()
        .map(this::converterParaDto).toList();
    }

    public AutorResponseDto encontraAutorPorId (Long id){
       Autor autor = buscarAutor(id);
       return converterParaDto(autor);
    }

    public void deletarPorId (Long id) {
        if (!autorRepository.existsById(id)) {
            throw new AutorNaoEncontrado("Autor com id "+id+" não encontrado");
        }
        autorRepository.deleteById(id);
    }

    public AutorResponseDto trocarAutor (Long id, AutorRequestDto dto){
        Autor autor = buscarAutor(id);

         autor.setNome(dto.nome());
         autorRepository.save(autor);
         
         return converterParaDto(autor);
          
        
    }

    public List<AutorResponseDto> procurarAutorPorNome (String nome){
        return autorRepository.findByNomeContainingIgnoreCase(nome)
        .stream().map(this::converterParaDto).toList();
    }
}
