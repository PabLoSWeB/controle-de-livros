package com.example.Controle.de.Livros.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Controle.de.Livros.dto.LivroRequestDto;
import com.example.Controle.de.Livros.dto.LivroResponseDto;
import com.example.Controle.de.Livros.model.Livros;
import com.example.Controle.de.Livros.service.LivroService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/livro")
public class LivroController {
    
    private final LivroService livroService;

    public LivroController (LivroService livroService){
        this.livroService = livroService;
    }

    @PostMapping("/salvar")
    public LivroResponseDto salvar(@Valid @RequestBody LivroRequestDto livroRequestDto) {
        
        return livroService.salvar(livroRequestDto);
    }

    @GetMapping("/listar")
    public List<Livros> litar() {
        return livroService.listarTodos();
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Livros> buscarPorId(@PathVariable Long id) {
        Livros livros = livroService.buscarLivrosPorId(id);
        return ResponseEntity.ok(livros);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity <String> deletarPorID (@PathVariable Long id) {
        livroService.deletarPorId(id);
        return ResponseEntity.ok("Livro Deletado");
    }

    @PatchMapping("/emprestado/{id}")
    public ResponseEntity<Livros> emprestarLivros (@PathVariable Long id) {
        Livros livros = livroService.emprestarLivros(id);
        return ResponseEntity.ok(livros);
    }

    @PatchMapping("/devolver/{id}")
    public ResponseEntity<Livros> devolverLivros (@PathVariable Long id) {
        Livros livros = livroService.devolverLivros(id);
        return ResponseEntity.ok(livros);
    }

    @GetMapping("/emprestados")
    public ResponseEntity<List<Livros>> listarEmprestados() {
        return ResponseEntity.ok(livroService.listarEmprestados());
    }
    
    @GetMapping("/disponiveis")
    public ResponseEntity<List<Livros>> listarDisposniveis() {
        return ResponseEntity.ok(livroService.listarDisponiveis());
    }
    
    @GetMapping("/titulo")
    public ResponseEntity<List<Livros>> buscarPorAutorETitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(livroService.buscarPorTitulo(titulo));
    }

    @PutMapping("/atualizar/{id}")
public ResponseEntity<LivroResponseDto> atualizar(
        @PathVariable Long id,
        @Valid @RequestBody LivroRequestDto dto) {

    Livros livroAtualizado = livroService.atualizarCompleto(id, dto);

    return ResponseEntity.ok(new LivroResponseDto(
        livroAtualizado.getTitulo(),
        livroAtualizado.getAutor(),
        livroAtualizado.getEmprestado()
    ));
}
}
    
