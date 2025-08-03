package com.raphael.pessoas.pessoa.utils;

import com.raphael.pessoas.pessoa.exceptions.NotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MessageExceptionResponse {
    private final MessageSourceGlobalResponses messageSourceGlobalResponses;

    public NotFoundException notFoundException(String key, Object... args) {
        String message = messageSourceGlobalResponses.getMensagemArgs(key, args);
        return new NotFoundException(message);
    }
}
