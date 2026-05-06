package com.estudo.produtos_api.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * @RestControllerAdvice é o "HttpInterceptor" global do Spring Boot para tratamento de erros.
 * Ele intercepta qualquer exceção lançada pelos nossos Controllers e Services e converte em
 * uma resposta HTTP padronizada.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // Criamos um Record simples para padronizar o corpo da resposta de erro
    public record ErrorResponse(String mensagem, int status) {}

    /**
     * @ExceptionHandler avisa o Spring: "Quando alguém jogar uma ResourceNotFoundException em qualquer
     * lugar da aplicação, chame este método aqui para resolver".
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        log.warn("Recurso não encontrado: {}", ex.getMessage());
        // Status 404 - Not Found
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(ex.getMessage(), 404));
    }

    /**
     * Intercepta erros de validação (quando o @Valid falha no Controller).
     * Mapeia a lista de erros do Spring para um formato JSON mais amigável:
     * { "campo": "mensagem de erro" }
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> erros = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(FieldError::getField, FieldError::getDefaultMessage));
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }

    /**
     * Trata qualquer outra exceção genérica (NullPointerException, erro de banco, etc)
     * para não vazar a StackTrace inteira pro cliente.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        log.error("Erro inesperado no servidor", ex);
        // Status 500 - Internal Server Error
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Ocorreu um erro interno no servidor", 500));
    }
}
