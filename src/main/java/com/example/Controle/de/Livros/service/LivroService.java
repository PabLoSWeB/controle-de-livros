package com.example.Controle.de.Livros.service;

import java.util.List;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Controle.de.Livros.dto.AutorResponseDto;
import com.example.Controle.de.Livros.dto.LivroRequestDto;
import com.example.Controle.de.Livros.dto.LivroResponseDto;
import com.example.Controle.de.Livros.exceptionAutor.AutorNaoEncontrado;
import com.example.Controle.de.Livros.exceptionLivro.LivroEmprestadoException;
import com.example.Controle.de.Livros.exceptionLivro.LivroNaoEmprestadoException;
import com.example.Controle.de.Livros.exceptionLivro.LivroNaoEncontradoException;
import com.example.Controle.de.Livros.model.Autor;
import com.example.Controle.de.Livros.model.Livros;
import com.example.Controle.de.Livros.repository.AutorRepository;
import com.example.Controle.de.Livros.repository.LivroRepository;

@Service
public class LivroService {
    
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public LivroService (LivroRepository livroRepository, AutorRepository autorRepository){
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
     
    }
    private LivroResponseDto converterParaDto (Livros livro) {
        AutorResponseDto autorResponseDto = new AutorResponseDto(
            livro.getAutor().getId(),
            livro.getAutor().getNome()       
        );
        return new LivroResponseDto(
            livro.getId(),
            livro.getTitulo(),
            autorResponseDto,
            livro.getEmprestado()
        );
   }

    private Livros buscarLivro (Long id){
        return livroRepository.findById(id).orElseThrow(()-> 
        new LivroNaoEncontradoException("Livro com ID "+id+" não encontrado"));
    }

    private Autor buscarAutor (Long id){
        return autorRepository.findById(id)
        .orElseThrow(()-> new AutorNaoEncontrado("Autor não encontrado"));
    }

    public LivroResponseDto salvar (LivroRequestDto livroRequestDto){
        Autor autor = buscarAutor(livroRequestDto.autorId());

        Livros livros = new Livros();

        livros.setTitulo(livroRequestDto.titulo());
        livros.setAutor(autor);
        livros.setEmprestado(false);

        livroRepository.save(livros);

        return converterParaDto(livros);

    }


    public List<LivroResponseDto> listarTodos () {
        return livroRepository.findAll().stream()
        .map(this::converterParaDto).toList();
}

    public LivroResponseDto buscarLivrosPorId (Long id) {
        Livros livro = buscarLivro(id);
        return converterParaDto(livro);
    }

    public void deletarPorId (Long id) {
        buscarLivro(id);
        livroRepository.deleteById(id);

    }

    public LivroResponseDto emprestarLivros (Long id){
        Livros livro = buscarLivro(id);
        if (livro.getEmprestado().equals(false)) {
            livro.setEmprestado(true);
            livroRepository.save(livro);
            return converterParaDto(livro);
        }

        throw new LivroEmprestadoException("Este livro já foi emprestado!");
    }

    public LivroResponseDto devolverLivros (Long id){
        Livros livro = buscarLivro(id);
        if (livro.getEmprestado().equals(true)) {
            livro.setEmprestado(false);
            livroRepository.save(livro);
            return converterParaDto(livro);
        }

        throw new LivroNaoEmprestadoException("Este livro foi devolvido!");
    }

    public LivroResponseDto atualizarCompleto(Long id, LivroRequestDto dto) {
        Autor autor = buscarAutor(dto.autorId());
    Livros livro = buscarLivro(id);

    livro.setTitulo(dto.titulo());
    livro.setAutor(autor);
    livro.setEmprestado(dto.emprestado());
    livroRepository.save(livro);

    return converterParaDto(livro);
}

    public List<LivroResponseDto> listarEmprestados (){
        return livroRepository.findByEmprestadoTrue().stream().
        map(this::converterParaDto).toList();
    }

    public List<LivroResponseDto> listarDisponiveis (){
        return livroRepository.findByEmprestadoFalse().stream()
        .map(this::converterParaDto).toList();
    }

    public List<LivroResponseDto> buscarPorTitulo (String titulo){
        return livroRepository.findByTituloContainingIgnoreCase(titulo).
        stream().map(this::converterParaDto).toList();
        
    }

    public Page<LivroResponseDto> listarTodosPaginado(Pageable pageable) {
        return livroRepository.findAll(pageable).map(this::converterParaDto);
    }



}