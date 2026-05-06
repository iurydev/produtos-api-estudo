package com.estudo.produtos_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

/**
 * Este DTO é usado para receber dados do cliente (POST / PUT).
 * Usamos a biblioteca de Validation do Jakarta para validar os campos antes
 * mesmo de chegarem no Controller. É o equivalente ao Validators do ReactiveForms no Angular!
 */
public record ProdutoRequest(
        
        // @NotBlank garante que não seja nulo nem vazio (nem apenas espaços)
        @NotBlank(message = "O nome do produto é obrigatório")
        @Size(min = 2, max = 100, message = "O nome deve ter entre 2 e 100 caracteres")
        String nome,

        @Size(max = 300, message = "A descrição não pode ter mais de 300 caracteres")
        String descricao,

        // @NotNull garante que não seja null
        // @Positive garante que o número seja maior que zero
        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        Double preco,

        // @PositiveOrZero permite zero, mas não números negativos
        @NotNull(message = "O estoque é obrigatório")
        @PositiveOrZero(message = "O estoque não pode ser negativo")
        Integer estoque
) {}
