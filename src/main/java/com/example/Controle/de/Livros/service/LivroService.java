package com.example.Controle.de.Livros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Controle.de.Livros.dto.LivroRequestDto;
import com.example.Controle.de.Livros.dto.LivroResponseDto;
import com.example.Controle.de.Livros.exception.LivroEmprestadoException;
import com.example.Controle.de.Livros.exception.LivroNaoEmprestadoException;
import com.example.Controle.de.Livros.exception.LivroNaoEncontradoException;
import com.example.Controle.de.Livros.model.Livros;
import com.example.Controle.de.Livros.repository.LivroRepository;

@Service
public class LivroService {
    
    private final LivroRepository livroRepository;

    public LivroService (LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public LivroResponseDto salvar (LivroRequestDto livroRequestDto){
        Livros livros = new Livros();

        livros.setTitulo(livroRequestDto.titulo());
        livros.setAutor(livroRequestDto.autor());
        livros.setEmprestado(false);

        livroRepository.save(livros);

        return new LivroResponseDto(
            livros.getTitulo(),
            livros.getAutor(),
            livros.getEmprestado()
        );

    }

    public List<Livros> listarTodos () {
        return livroRepository.findAll();
}

    public Livros buscarLivrosPorId (Long id) {
        return livroRepository.findById(id).orElseThrow(()-> 
        new LivroNaoEncontradoException("Livro com ID "+id+" não encontrado"));
    }

    public void deletarPorId (Long id) {
        if (!livroRepository.existsById(id)) {
            throw new LivroNaoEncontradoException("Livro com ID "+id+" não encontrado");
        }
        livroRepository.deleteById(id);

    }

    public Livros emprestarLivros (Long id){
        Livros livros = buscarLivrosPorId(id);
        if (livros.getEmprestado().equals(false)) {
            livros.setEmprestado(true);
            return livroRepository.save(livros);
        }

        throw new LivroEmprestadoException("Este livro já foi emprestado!");
    }

    public Livros devolverLivros (Long id){
        Livros livros = buscarLivrosPorId(id);
        if (livros.getEmprestado().equals(true)) {
            livros.setEmprestado(false);
            return livroRepository.save(livros);
        }

        throw new LivroNaoEmprestadoException("Este livro foi devolvido!");
    }

    public Livros atualizarCompleto(Long id, LivroRequestDto dto) {
    Livros livros = buscarLivrosPorId(id);

    livros.setTitulo(dto.titulo());
    livros.setAutor(dto.autor());
    livros.setEmprestado(dto.emprestado());

    return livroRepository.save(livros);
}

    public List<Livros> listarEmprestados (){
        return livroRepository.findByEmprestadoTrue();
    }

    public List<Livros> listarDisponiveis (){
        return livroRepository.findByEmprestadoFalse();
    }

    public List<Livros> buscarPorTitulo (String titulo){
        return livroRepository.findByTituloContainingIgnoreCase(titulo);
    }



}