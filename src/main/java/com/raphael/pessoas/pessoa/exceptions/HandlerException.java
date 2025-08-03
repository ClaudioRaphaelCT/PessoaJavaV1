package com.raphael.pessoas.pessoa.exceptions;

import com.raphael.pessoas.pessoa.dto.ExceptionGlobalResponse;
import com.raphael.pessoas.pessoa.utils.MessageSourceGlobalResponses;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@AllArgsConstructor
public class HandlerException {
    private final MessageSourceGlobalResponses messageSourceGlobalResponses;


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionGlobalResponse> methodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String msg = messageSourceGlobalResponses.getMensagem(error.getDefaultMessage());
            erros.put(error.getField(), msg);
        });
        ExceptionGlobalResponse response = new ExceptionGlobalResponse(
                LocalDateTime.now(),
                "Requisicao enviada no body, invalida.",
                erros
        );
        return ResponseEntity.badRequest().body(response);
    }
}
