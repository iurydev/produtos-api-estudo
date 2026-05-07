# 🚀 Produtos API - Do Angular ao Spring Boot

Este projeto é uma API RESTful de estudo criada para acelerar a curva de aprendizado em **Java e Spring Boot**, focando especialmente em desenvolvedores seniores que já possuem vasta experiência no frontend com **Angular e TypeScript**.

O objetivo aqui é pular a "sintaxe básica" e ir direto ao que importa: Arquitetura, Injeção de Dependências, ORM, Tratamento de Erros e Padrões de Projeto (como DTOs).

---

## 🧠 Paralelo Mental: Angular ↔ Spring Boot

Se você já entende a arquitetura de uma aplicação Angular robusta, você já entende a base do Spring Boot. As peças do quebra-cabeça apenas mudam de nome:

| Conceito no Angular | O que é no Spring Boot | Onde ver no projeto |
| :--- | :--- | :--- |
| `@Injectable()` (Service) | `@Service` | `ProdutoService.java` |
| Componentes (`@Component`) / Rotas | `@RestController` + `@RequestMapping` | `ProdutoController.java` |
| Injeção no Construtor (`constructor(private srv: Srv)`) | `@RequiredArgsConstructor` (Lombok) | Presente em Services e Controllers |
| HttpInterceptor de Erros | `@RestControllerAdvice` (`GlobalExceptionHandler`) | `exception/GlobalExceptionHandler.java` |
| Model / Interface TypeScript | Entidade (`@Entity`) e DTO (`Record`) | `model/Produto.java` e `dto/ProdutoResponse.java` |
| Validators (Reactive Forms) | Jakarta Validation (`@Valid`, `@NotBlank`) | `dto/ProdutoRequest.java` |
| HttpClient (Requisições pro Backend) | Spring Data JPA (`@Repository`) (Requisições pro Banco)| `repository/ProdutoRepository.java` |
| RxJS / Observables | Java Streams API / `Optional<T>` | `ProdutoService.java` |

---

## 🛠️ Stack Tecnológica Utilizada

- **Java 17+** (Aproveitando os novos `Records` para DTOs)
- **Spring Boot 3.x**
  - **Spring Web** (Para a criação da API REST MVC)
  - **Spring Data JPA** (Para comunicação com o banco via Hibernate)
  - **Spring Validation** (Para validação dos dados de entrada)
- **H2 Database** (Banco de dados em memória para testes rápidos)
- **Lombok** (Para reduzir boilerplate de getters/setters/construtores)

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos
- JDK 17+ instalado na máquina
- Maven (Opcional, pois o projeto usa o wrapper `mvnw`)

### Passos

1. Clone o repositório.
2. Na raiz do projeto, execute o comando (no Windows):
   ```bash
   ./mvnw spring-boot:run
   ```
3. A aplicação subirá na porta **8080**.
4. O banco de dados **H2** será populado automaticamente com dados iniciais graças ao nosso `DataInitializer.java`.

### Acessando o Banco H2 (Console Web)
- **URL:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:produtosdb`
- **User:** `sa`
- **Password:** *(deixe em branco)*

---

## 📚 Documentação Adicional

Para entender o passo a passo de como cada camada foi construída e os motivos arquiteturais por trás das escolhas, consulte o arquivo [WALKTHROUGH.md](./WALKTHROUGH.md).
