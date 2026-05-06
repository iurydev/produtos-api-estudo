package com.estudo.produtos_api.exception;

/**
 * Exceção customizada para quando não encontrarmos um recurso (Produto, Categoria, etc) no banco de dados.
 * Ela herda de RuntimeException, o que significa que é uma exceção "Unchecked".
 * O @Transactional do Spring FAZ ROLLBACK automático quando ocorre uma RuntimeException.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
