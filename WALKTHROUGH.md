# 👣 Walkthrough: Construção Passo a Passo do CRUD

Este documento detalha o que foi implementado em cada camada da nossa API de Produtos, servindo como um excelente guia de revisão para entrevistas e consultas futuras.

---

## 1. Modelagem Inicial (`Produto.java` e `application.properties`)

Começamos configurando nossa conexão com o banco em memória (H2) via `application.properties`, ativando o **Hibernate** com a propriedade `create-drop` para gerar nossas tabelas automaticamente ao subir o projeto.

Na entidade `Produto.java`, usamos:
- `@Entity` para avisar o Hibernate que a classe é uma tabela do banco.
- `@Id` e `@GeneratedValue(strategy = GenerationType.IDENTITY)` para criar a Chave Primária Auto-Incremental.
- Anotações do **Lombok** (`@Getter`, `@Setter`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor`) para eliminar o código boilerplate de Java antigo. 
- *Atenção:* O `equals` e `hashCode` devem ser baseados **apenas no ID** (`@EqualsAndHashCode(of = "id")`) para evitar bugs em coleções (Sets) causados pelo Lazy Loading.

Criamos também o `ProdutoRepository.java`, uma interface mágica que estende `JpaRepository`. Ela nos dá acesso a todo o CRUD SQL sem escrevermos nenhuma query manual.

---

## 2. Padrão DTO e Leitura de Dados (`ProdutoResponse` e `GET`)

### Por que DTO (Data Transfer Object)?
Nunca devemos retornar a Entidade de Banco de Dados (`Produto.java`) diretamente para a internet. Isso causa vazamento de dados sensíveis e loops infinitos no serializador JSON. 
Criamos o `ProdutoResponse.java` usando o novo recurso **`record`** do Java (classes de dados imutáveis perfeitas para trafegar informações) e aplicamos um *Factory Method* estático `fromEntity` nele.

### Service e Controller (As regras do jogo)
No `ProdutoService.java` (o equivalente ao nosso `@Injectable` no Angular), usamos a anotação `@Transactional(readOnly = true)`. Como a operação é só de leitura, isso desliga o **Dirty Checking** do Hibernate, deixando a resposta mais rápida.
No `ProdutoController.java` (`@RestController`), criamos o endpoint `@GetMapping` para expor nossos dados de volta ao cliente encapsulados na classe `ResponseEntity.ok()`.

---

## 3. Busca Específica e Interceptação de Erros (`GET /{id}`)

Usamos a anotação `@PathVariable` no Controller para pegar o ID da URL, de forma idêntica a como você faria com o `ActivatedRoute` no Angular.

No Service, o Spring Data JPA nos retorna um `Optional<Produto>`. O `Optional` é a maneira moderna do Java de evitar o temido `NullPointerException`. Encadeamos um `orElseThrow()` para lançar uma `ResourceNotFoundException` caso o ID não exista.

### O Pulo do Gato: `@RestControllerAdvice`
Em vez de colocarmos blocos `try/catch` horríveis dentro de cada Controller, criamos a classe `GlobalExceptionHandler.java`.
Anotada com `@RestControllerAdvice`, ela funciona exatamente como um `HttpInterceptor` do Angular: intercepta a exceção lançada em qualquer lugar da aplicação e a formata em um JSON amigável e limpo, retornando o *Status HTTP 404 (Not Found)* adequadamente.

---

## 4. Criação e Validações (`POST`)

Para criar os produtos, introduzimos o `ProdutoRequest.java`, outro DTO (Record) de entrada de dados.

### Validação Limpa e Direta
Usamos o **Jakarta Validation** com anotações como `@NotBlank`, `@Size` e `@Positive` diretamente nos campos do Record. 
No Controller, o método `@PostMapping` recebeu as anotações `@Valid` e `@RequestBody` (responsável por converter o JSON em objeto Java). Se o JSON não respeitar as regras do Request, a aplicação nem chega ao nosso Service!
Nós evoluímos nosso *GlobalExceptionHandler* para tratar o erro `MethodArgumentNotValidException` e retornar um `400 Bad Request` listando exatamente qual campo falhou.

No final da inserção, retornamos `HttpStatus.CREATED` (201).

---

## 5. Atualização (`PUT`) e Deleção (`DELETE`)

A grande mágica da Etapa 5 ocorreu no `ProdutoService.java`, no método de atualizar.

Se você observar o código, **NÃO usamos `repository.save()`**.
O método está com `@Transactional`. Quando chamamos o `findById()`, a entidade passa a ser **Gerenciada (Persistent)** pelo Hibernate. Qualquer alteração nos campos dessa entidade (`produto.setNome(...)`) sofrerá **Dirty Checking**. No momento em que o método terminar, o Hibernate percebe as alterações e **dispara um UPDATE sozinho**. Essa é uma das características mais pedidas em entrevistas!

No método deletar (`DELETE`), retornamos um simples `ResponseEntity.noContent().build()` (HTTP 204), que é a melhor prática REST.

---

## 6. Populando o Banco (Seeder)

Para não precisarmos criar os mesmos produtos toda vez que reiniciamos o servidor (lembre-se que o H2 é apagado em memória com o `create-drop`), criamos a classe `DataInitializer.java` implementando `CommandLineRunner`.

O método `run()` dessa classe é automaticamente executado pelo Spring Boot **assim que o servidor web termina de subir**. Nela, chamamos `produtoRepository.saveAll()` para ter uma massa de dados inicial sempre pronta para testar nossa API maravilhosa!
