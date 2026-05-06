package com.estudo.produtos_api.service;

import com.estudo.produtos_api.dto.ProdutoResponse;
import com.estudo.produtos_api.dto.ProdutoRequest;
import com.estudo.produtos_api.model.Produto;
import com.estudo.produtos_api.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.estudo.produtos_api.exception.ResourceNotFoundException;

import java.util.List;

/**
 * @Service diz ao Spring que esta classe contém as Regras de Negócio da aplicação.
 * Funciona como o @Injectable do Angular. O Spring vai instanciar essa classe no seu contêiner de injeção de dependência.
 */
@Service
/**
 * @RequiredArgsConstructor (Lombok) cria um construtor automaticamente com todos os atributos declarados como 'final'.
 * Esta é a melhor prática para Injeção de Dependência no Spring (injeção por construtor), substituindo o uso do @Autowired nos campos.
 */
@RequiredArgsConstructor
/**
 * @Slf4j (Lombok) injeta um objeto de log ('log') pronto para usarmos. É equivalente a fazer:
 * private static final Logger log = LoggerFactory.getLogger(ProdutoService.class);
 */
@Slf4j
public class ProdutoService {

    // Dependência do repositório, injetada pelo construtor gerado pelo @RequiredArgsConstructor
    private final ProdutoRepository repository;

    /**
     * @Transactional(readOnly = true) é uma otimização do Hibernate.
     * Dizemos que este método APENAS LÊ dados. O Hibernate não vai gastar processamento tirando "snapshots"
     * das entidades (dirty checking), deixando as consultas mais rápidas.
     */
    @Transactional(readOnly = true)
    public List<ProdutoResponse> listarTodos() {
        log.info("Buscando todos os produtos no banco de dados");
        
        // 1. Buscamos todas as entidades (List<Produto>) no banco através do repositório.
        // 2. Transformamos em uma stream (como o RXJS ou os métodos de array map/filter do JS).
        // 3. Mapeamos cada Produto para um ProdutoResponse usando nosso Factory Method.
        // 4. Transformamos de volta em uma Lista.
        return repository.findAll()
                .stream()
                .map(ProdutoResponse::fromEntity)
                .toList();
    }

    /**
     * Busca um produto específico pelo seu ID.
     */
    @Transactional(readOnly = true)
    public ProdutoResponse buscarPorId(Long id) {
        log.info("Buscando produto com id: {}", id);
        
        // O findById do Spring Data JPA retorna um Optional<Produto>.
        // Usamos o orElseThrow para lançar nossa exceção customizada caso o produto não exista (retornando 404).
        // Se existir, passamos ele para o Factory Method mapear para o DTO.
        return repository.findById(id)
                .map(ProdutoResponse::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com id: " + id));
    }

    /**
     * Cria um novo produto no banco de dados.
     * @Transactional sem readOnly=true, pois vamos alterar o estado do banco.
     */
    @Transactional
    public ProdutoResponse criar(ProdutoRequest dto) {
        log.info("Criando novo produto: {}", dto.nome());
        
        // Convertendo o DTO de request para Entidade (usando o padrão Builder do Lombok)
        Produto produto = Produto.builder()
                .nome(dto.nome())
                .descricao(dto.descricao())
                .preco(dto.preco())
                .estoque(dto.estoque())
                .build();
                
        // Salvando no banco
        Produto produtoSalvo = repository.save(produto);
        
        // Retornando o DTO de response
        return ProdutoResponse.fromEntity(produtoSalvo);
    }
}
