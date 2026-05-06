package com.estudo.produtos_api.repository;

import com.estudo.produtos_api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Repository é opcional quando estendemos JpaRepository, mas é uma boa prática para indicar
 * que esta interface pertence à camada de persistência.
 *
 * JpaRepository é uma interface do Spring Data JPA que já nos dá pronto todos os métodos básicos de um CRUD
 * (save, findAll, findById, deleteById, etc), além de paginação e ordenação (PagingAndSortingRepository).
 *
 * É análogo a criar um Service genérico no Angular que faz requisições HTTP básicas para um endpoint,
 * só que aqui ele está gerando as queries SQL por baixo dos panos!
 *
 * Os genéricos indicam: <Entidade, TipoDaChavePrimaria>
 * Produto: a classe que vai ser mapeada para o banco.
 * Long: O tipo do ID do Produto.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // O Spring Data JPA é incrível: apenas declarando a assinatura do método seguindo o padrão
    // de nomenclatura (findBy + NomeDoCampo + Containing + IgnoreCase), ele cria a query SQL automaticamente!
    // Aqui estamos buscando produtos cujo nome contenha o texto informado, ignorando letras maiúsculas/minúsculas.
    // List<Produto> findByNomeContainingIgnoreCase(String nome);
}
