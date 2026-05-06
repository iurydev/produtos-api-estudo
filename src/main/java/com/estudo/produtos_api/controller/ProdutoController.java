package com.estudo.produtos_api.controller;

import com.estudo.produtos_api.dto.ProdutoResponse;
import com.estudo.produtos_api.dto.ProdutoRequest;
import com.estudo.produtos_api.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @RestController é uma especialização de @Controller.
 * Indica que a classe toda vai tratar requisições HTTP e que as respostas serão serializadas diretamente no corpo
 * da resposta (normalmente em JSON). É o equivalente a um Controller em NestJS.
 */
@RestController
/**
 * @RequestMapping define a rota base (prefixo) para todos os endpoints desta classe.
 */
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    // A camada de Controller NUNCA deve acessar o banco de dados (Repository) diretamente.
    // O Controller chama o Service, que chama o Repository. Essa é a arquitetura MVC clássica do Spring.
    private final ProdutoService service;

    /**
     * @GetMapping mapeia requisições HTTP GET para este método.
     * Como não passamos nada no parênteses, ele vai escutar no caminho base da classe: GET /api/produtos.
     * 
     * ResponseEntity é o wrapper do Spring para a resposta HTTP inteira. Ele permite configurarmos
     * o Status Code (200, 404, 500, etc) e os Headers, além do corpo da resposta (body).
     */
    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> listarTodos() {
        // Chamamos o serviço para obter a lista de DTOs.
        List<ProdutoResponse> produtos = service.listarTodos();
        
        // Retornamos um ResponseEntity com status 200 OK e a lista no corpo da resposta.
        return ResponseEntity.ok(produtos);
    }

    /**
     * @GetMapping("/{id}") mapeia requisições HTTP GET que recebem um parâmetro na URL.
     * Ex: GET /api/produtos/1
     * 
     * @PathVariable pega o valor '{id}' da URL e joga na variável Long id.
     * É o equivalente ao ActivatedRoute.snapshot.paramMap.get('id') do Angular.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> buscarPorId(@PathVariable Long id) {
        ProdutoResponse produto = service.buscarPorId(id);
        return ResponseEntity.ok(produto);
    }

    /**
     * @PostMapping mapeia requisições HTTP POST.
     * @RequestBody pega o JSON enviado no corpo da requisição e transforma no nosso objeto Java (ProdutoRequest).
     * @Valid ativa as anotações de validação (@NotBlank, @Positive) que colocamos no DTO. Se falhar, joga exceção
     * que é capturada pelo nosso GlobalExceptionHandler.
     */
    @PostMapping
    public ResponseEntity<ProdutoResponse> criar(@Valid @RequestBody ProdutoRequest dto) {
        ProdutoResponse criado = service.criar(dto);
        // Retorna status 201 Created (Padrão REST para criação)
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * @PutMapping("/{id}") mapeia requisições HTTP PUT.
     * Recebemos o ID pela URL (@PathVariable) e os novos dados pelo corpo (@RequestBody com @Valid).
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar(
            @PathVariable Long id, 
            @Valid @RequestBody ProdutoRequest dto) {
        
        ProdutoResponse atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    /**
     * @DeleteMapping("/{id}") mapeia requisições HTTP DELETE.
     * Como estamos apenas deletando, não precisamos retornar nenhum corpo (body).
     * O padrão REST é retornar HTTP 204 No Content.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
