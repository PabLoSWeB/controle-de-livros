package com.example.Controle.de.Livros.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.Controle.de.Livros.dto.AutorRequestDto;
import com.example.Controle.de.Livros.dto.AutorResponseDto;
import com.example.Controle.de.Livros.service.AutorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/autor")
public class AutorController {
    
    private final AutorService autorService;

    public AutorController (AutorService autorService) {
        this.autorService = autorService;
    }

    @Operation(
        summary = "Cadastrar autores",
        description = "Registra o nome do autor e sua identiicação"
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "201",
        description = "Operação realizada com sucesso."
    )
})
    @PostMapping("/salvo")
    public  ResponseEntity<AutorResponseDto> salvar(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Dados necessários para cadastro", required = true) 
    @Valid @RequestBody AutorRequestDto autorRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(autorService.salvar(autorRequestDto));
    }
    
    @Operation(
        summary = "Listar Autores",
        description = "Retorna uma lista completa de autores, incluindo sua identificação"
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Operação realizada com sucesso."
    )
})
    @GetMapping("/listar")
    public List<AutorResponseDto> listar() {
        return autorService.listar();
    }

    @Operation(
        summary = "Buscar autor por ID",
        description = "Retorna o autor e sua identificação"
    )
    
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Retorna o autor e sua identificação"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "A identificação do autor não foi encontrada"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Os dados da requisição estão inválidos"
        )
    })
    @GetMapping("/buscar/{id}")
    public ResponseEntity<AutorResponseDto> buscaraAutorPorId(@Parameter(description = "Identificador do autor", example = "1") 
    @PathVariable long id) {
        AutorResponseDto autor = autorService.encontraAutorPorId(id);
        return ResponseEntity.ok(autor);
    }

    @Operation(
        summary = "Remove autores",
        description = "Remove um autor cadastrado por sua identificação(Id)"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "O autor foi removido"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "O autor que deseja remover não foi encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "A requisição possui dados inválidos"
        )
    })
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletarAutorPorId(@Parameter(description = "Identificador do autor", example = "1") 
        @PathVariable Long id) {
        autorService.deletarPorId(id);
        return ResponseEntity.ok("Autor deletado");

    }

    @Operation(
        summary = "Atualizar autor",
        description = "Atualiza o autor identificado"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Autor atualizado"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "O autor procurado por sua identificação(Id) não foi encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Os dados inseridos são invalidos"
        )
    })
    @PutMapping("/trocar/{id}")
    public ResponseEntity<AutorResponseDto> trocarAutor
    (    @Parameter(
        description = "Identificador do autor.",
        example = "1"
    ) @PathVariable Long id,@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Dados necessários para atualização do autor")
     @RequestBody AutorRequestDto autorRequestDto) {
        
        AutorResponseDto autorTrocado = autorService.trocarAutor(id, autorRequestDto);

        return ResponseEntity.ok(autorTrocado);
    }
    
    @Operation(
        summary = "Procurar por nome de Autores",
        description = "Retorna uma lista de autores"
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Operação realizada com sucesso."
    )
})
    @GetMapping("/nome")
    public ResponseEntity<List<AutorResponseDto>> procurarAutorPorNome(@Parameter(description = "Nome do autor", example = "Machado de Assis")
        @RequestParam String nome) {
        return ResponseEntity.ok(autorService.procurarAutorPorNome(nome));
    }
    
    
    
}
