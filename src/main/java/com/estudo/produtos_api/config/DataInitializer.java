package com.estudo.produtos_api.config;

import com.estudo.produtos_api.model.Produto;
import com.estudo.produtos_api.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @Component diz ao Spring para gerenciar esta classe como um Bean.
 * 
 * Implementar CommandLineRunner faz com que o método run() seja executado automaticamente
 * assim que o Spring Boot terminar de subir completamente a aplicação.
 * É perfeito para popular o banco de dados no momento da inicialização (seeder)!
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ProdutoRepository produtoRepository;

    @Override
    public void run(String... args) {
        log.info("Iniciando a carga de dados iniciais no banco H2...");

        // Usamos saveAll para salvar uma lista de objetos de uma vez
        produtoRepository.saveAll(List.of(
                Produto.builder()
                        .nome("Notebook Dell XPS")
                        .descricao("Notebook focado em produtividade")
                        .preco(8500.0)
                        .estoque(15)
                        .build(),
                
                Produto.builder()
                        .nome("Mouse Logitech MX Master 3")
                        .descricao("Mouse ergonômico excelente para desenvolvedores")
                        .preco(500.0)
                        .estoque(30)
                        .build(),
                
                Produto.builder()
                        .nome("Teclado Keychron K2")
                        .descricao("Teclado mecânico sem fio")
                        .preco(750.0)
                        .estoque(10)
                        .build()
        ));

        log.info("Carga de dados finalizada! Total de produtos no banco: {}", produtoRepository.count());
    }
}
