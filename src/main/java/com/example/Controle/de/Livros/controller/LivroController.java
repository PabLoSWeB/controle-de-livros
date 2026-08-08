package com.example.Controle.de.Livros.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Controle.de.Livros.dto.LivroRequestDto;
import com.example.Controle.de.Livros.dto.LivroResponseDto;
import com.example.Controle.de.Livros.service.LivroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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

    @Operation(
        summary = "Cadastrar livro",
        description = "Registra um novo livro informando seu título e o autor associado."
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "201",
        description = "Operação realizada com sucesso."
    )})
    @PostMapping("/salvar")
    public ResponseEntity<LivroResponseDto> salvar(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Dados necessários para cadastro", required = true) 
    @Valid @RequestBody LivroRequestDto livroRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(livroService.salvar(livroRequestDto));
    }

    @Operation (
        summary = "Listar livros",
        description = "Retorna a lista completa de livros cadastrados, incluindo informações do autor e disponibilidade" 
    )
    @GetMapping("/listar")
    public List<LivroResponseDto> listar() {
        return livroService.listarTodos();
    }

    @Operation(
        summary = "Buscar Livros por ID",
        description = "Retorna um livro cadastrado a partir do seu identificador (ID)."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Retorna os dados do livro encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "A requisição possui dados inválidos"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "O ID inserido não foi encontrado"
        )
           
    })
    @GetMapping("/id/{id}")
    public ResponseEntity<LivroResponseDto> buscarPorId(@Parameter(description = "Identificador do livro",
        example = "1"
    )
     @PathVariable Long id)
      {
        return ResponseEntity.ok(livroService.buscarLivrosPorId(id));
    }

    @Operation(
        summary = "Deletar Livros por ID",
        description = "Remove um livro cadastrado por meio do seu identificador (ID)."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Livro removido com sucesso."
        ),
        @ApiResponse(
            responseCode = "404",
            description = "o ID inserido do livro desejado não foi encontrado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "A requisição possui dados inválidos"
        )
    })
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity <String> deletarPorID (@Parameter(description = "Identificador do livro", example = "2") 
     @PathVariable Long id) {
        livroService.deletarPorId(id);
        return ResponseEntity.ok("Livro Deletado");
    }

    @Operation(
        summary = "Emprestar livro",
        description = "Atualizar o status do livro para emprestado."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Retornar os dados do livro emprestado"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "A identificação do livro não foi encontrada"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Os dados da requisição estão inválidos"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "Esta ação já foi realizada"
        )
    })
    @PatchMapping("/emprestado/{id}")
    public ResponseEntity<LivroResponseDto> emprestarLivros (@Parameter(description = "Identificador do livro", example = "1") 
    @PathVariable Long id) {
        return ResponseEntity.ok(livroService.emprestarLivros(id));
    }

    @Operation(
        summary = "Devolver Livros",
        description = "Atualiza o status do livro para disponível."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Retorna os dados do livro devolvido"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "A identiicação do livro não foi encontrada"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Os dados da requisição estão inválidos"
        ),
        @ApiResponse(
            responseCode = "409",
            description = "O livro já foi devolvido"
        )
    })
    @PatchMapping("/devolver/{id}")
    public ResponseEntity<LivroResponseDto> devolverLivros (@Parameter(description = "Identificador do livro", example = "1") 
    @PathVariable Long id) {
        return ResponseEntity.ok(livroService.devolverLivros(id));
    }

    @Operation(
        summary = "Listar livros Emprestados",
        description = "Retorna uma lista do Livros que foram emprestados"
    )
    @GetMapping("/emprestados")
    public ResponseEntity<List<LivroResponseDto>> listarEmprestados() {
        return ResponseEntity.ok(livroService.listarEmprestados());
    }
    
    @Operation(
        summary = "Listar livros Disponíveis",
        description = "Retorna uma lista dos livros disponíveis(livros já devolvidos)"
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Operação realizada com sucesso."
    )
})
    @GetMapping("/disponiveis")
    public ResponseEntity<List<LivroResponseDto>> listarDisposniveis() {
        return ResponseEntity.ok(livroService.listarDisponiveis());
    }
    
    @Operation(
        summary = "Busca livros por título",
        description = "Retorna uma lista de livros de acordo com o título inserido"
    )
    @GetMapping("/titulo")
    public ResponseEntity<List<LivroResponseDto>> buscarPorTitulo(@Parameter(description = "Título ou parte de um título",
        example = "Java Efetivo ou Java"
    )
    @RequestParam String titulo) {
        return ResponseEntity.ok(livroService.buscarPorTitulo(titulo));
    }

    @Operation(
        summary = "Atualizar Livro",
        description = "Atualiza todas as informações de um livro cadastrado por meio do seu identificador (ID)."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "O livro foi atualizado"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "O Json inserido é inválido"
        )
    })
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<LivroResponseDto> atualizar(
        @Parameter(description = "Identificador do livro", example = "2")  @PathVariable Long id,
        @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Dados necessários para atualização do livro") 
        @Valid @RequestBody LivroRequestDto dto) {

        return ResponseEntity.ok(livroService.atualizarCompleto(id, dto));

    
}
     @Operation(
        summary = "Listar livros por página",
        description = "Retorna uma lista paginada de livros conforme os parâmetros de paginação informados."
    )
    @ApiResponses({
    @ApiResponse(
        responseCode = "200",
        description = "Operação realizada com sucesso."
    )
})
    @GetMapping("/page")
    public ResponseEntity<Page<LivroResponseDto>> listarTodosPaginados(@Parameter(description = "Parâmetros de paginação(page, size)")
     Pageable pageable) {
        return ResponseEntity.ok(livroService.listarTodosPaginado(pageable));
}

}
    
