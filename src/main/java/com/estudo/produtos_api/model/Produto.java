package com.estudo.produtos_api.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * A anotação @Entity diz ao JPA (Hibernate) que esta classe representa uma tabela no banco de dados.
 * É como se fosse o modelo de dados de um serviço no Angular, mas aqui o framework cria a tabela real.
 */
@Entity
/**
 * Opcional, mas recomendado. Define o nome exato da tabela no banco.
 * Se não colocar, ele usa o nome da classe ('Produto').
 */
@Table(name = "produtos")
/**
 * Anotações do Lombok para gerar os getters e setters automaticamente em tempo de compilação.
 * Isso limpa o código, evitando aquele monte de boilerplate (getNome(), setNome()...).
 */
@Getter
@Setter
/**
 * O JPA exige que a entidade tenha um construtor vazio (sem argumentos).
 * @NoArgsConstructor gera esse construtor para nós.
 */
@NoArgsConstructor
/**
 * Gera um construtor com todos os atributos da classe. É útil para instanciar a classe de forma rápida,
 * especialmente quando usar a anotação @Builder abaixo.
 */
@AllArgsConstructor
/**
 * Implementa o padrão de projeto Builder (Produto.builder().nome("X").preco(10.0).build()).
 * Torna a criação de novos objetos muito mais legível.
 */
@Builder
/**
 * Muito importante: O equals e hashCode de uma Entidade JPA devem ser baseados apenas no ID (chave primária).
 * Usar os outros campos pode causar bugs silenciosos, principalmente quando colocamos a entidade em um Set
 * e depois alteramos algum dado dela.
 */
@EqualsAndHashCode(of = "id")
public class Produto {

    /**
     * @Id diz que este campo é a chave primária da tabela.
     */
    @Id
    /**
     * @GeneratedValue(strategy = GenerationType.IDENTITY) diz que o banco de dados é
     * responsável por gerar o valor deste ID (equivalente ao AUTO_INCREMENT no MySQL ou IDENTITY no H2/SQL Server).
     */
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @Column permite personalizar as regras da coluna na tabela.
     * nullable = false diz que o banco não aceitará um INSERT/UPDATE sem este campo (NOT NULL).
     * length = 100 define o tamanho máximo da string no banco (VARCHAR(100)).
     */
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 300)
    private String descricao;

    @Column(nullable = false)
    private Double preco;

    /**
     * @Builder.Default diz ao Builder gerado pelo Lombok para respeitar esse valor padrão
     * caso ele não seja passado.
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer estoque = 0;

}
