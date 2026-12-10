package com.libwiki.libwiki_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public record ErroResposta(Instant timestamp, int status, String erro, String mensagem,
                               List<CampoInvalido> campos) {}

    public record CampoInvalido(String campo, String mensagem) {}

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErroResposta> naoEncontrado(ResourceNotFoundException ex) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> validacao(MethodArgumentNotValidException ex) {
        List<CampoInvalido> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> new CampoInvalido(e.getField(), e.getDefaultMessage()))
                .toList();
        return resposta(HttpStatus.BAD_REQUEST, "Dados inválidos", campos);
    }

    private ResponseEntity<ErroResposta> resposta(HttpStatus status, String msg, List<CampoInvalido> campos) {
        return ResponseEntity.status(status)
                .body(new ErroResposta(Instant.now(), status.value(), status.getReasonPhrase(), msg, campos));
    }
}