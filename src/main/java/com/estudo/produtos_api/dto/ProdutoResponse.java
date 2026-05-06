package com.estudo.produtos_api.dto;

import com.estudo.produtos_api.model.Produto;

/**
 * DTO (Data Transfer Object) - Padrão arquitetural fundamental!
 * Nunca devemos retornar a Entidade (Produto.java) diretamente no Controller.
 * Por que?
 * 1. Segurança: A entidade pode ter dados sensíveis (senhas, regras de negócio internas).
 * 2. Flexibilidade: O JSON da API não precisa ter exatamente o mesmo formato do Banco de Dados.
 * 3. Prevenir Loop Infinito: Se houver relacionamentos (Produto -> Categoria -> Produto),
 *    o serializador JSON pode entrar em loop.
 *
 * A partir do Java 14+, usamos 'record' para criar DTOs.
 * Um 'record' é uma classe imutável (sem setters, apenas getters) perfeita para transportar dados.
 */
public record ProdutoResponse(
        Long id,
        String nome,
        String descricao,
        Double preco,
        Integer estoque
) {
    /**
     * Factory Method: Método estático auxiliar para converter a Entidade (Produto) neste DTO (ProdutoResponse).
     * Concentra a lógica de conversão num lugar só.
     */
    public static ProdutoResponse fromEntity(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getEstoque()
        );
    }
}
