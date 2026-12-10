package com.libwiki.libwiki_backend.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    public record ErroResposta(Instant timestamp, int status, String erro, String mensagem,
                               List<CampoInvalido> campos) {}

    public record CampoInvalido(String campo, String mensagem) {}

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> naoEncontrado(ResourceNotFoundException ex) {
        return montar(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    // Fallback: qualquer erro inesperado vira 500 no mesmo formato
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> inesperado(Exception ex) {
        log.error("Erro inesperado", ex);
        return montar(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno do servidor", null);
    }

    // Erros de validação do corpo (@Valid), com a lista de campos
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {
        List<CampoInvalido> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> new CampoInvalido(e.getField(), e.getDefaultMessage()))
                .toList();
        return montar(HttpStatus.BAD_REQUEST, "Dados inválidos", campos);
    }

    // Todas as demais exceções do Spring MVC (parâmetro ausente, JSON inválido,
    // tipo errado, rota inexistente, método não permitido...) passam por aqui
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(
            Exception ex, Object body, HttpHeaders headers,
            HttpStatusCode statusCode, WebRequest request) {
        return montar(HttpStatus.valueOf(statusCode.value()), ex.getMessage(), null);
    }

    private ResponseEntity<Object> montar(HttpStatus status, String msg, List<CampoInvalido> campos) {
        return ResponseEntity.status(status)
                .body(new ErroResposta(Instant.now(), status.value(), status.getReasonPhrase(), msg, campos));
    }
}