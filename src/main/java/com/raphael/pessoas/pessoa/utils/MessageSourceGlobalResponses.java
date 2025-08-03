package com.raphael.pessoas.pessoa.utils;

import com.raphael.pessoas.pessoa.dto.GlobalPessoaResponse;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Locale;

@Service
@AllArgsConstructor
public class MessageSourceGlobalResponses {
    private final MessageSource messageSource;
    private final Locale locale = LocaleContextHolder.getLocale();

    public String getMensagem(String key) {
        return messageSource.getMessage(key, null, locale);
    }

    public String getMensagemArgs(String key, Object... args) {
        return messageSource.getMessage(key, args, locale);
    }

    public <T> GlobalPessoaResponse<T> getMensagemPessoa(String key, T data, Object... args) {
        String mensagem = messageSource.getMessage(
                key,
                args,
                locale
        );
        return new GlobalPessoaResponse<>(
                LocalDateTime.now(),
                mensagem,
                data
        );
    }

    public <T> GlobalPessoaResponse<Void> getMensagemVoid(String key, T data, Object... args) {
        String mensagem = messageSource.getMessage(
                key,
                args,
                locale
        );
        return new GlobalPessoaResponse<Void>(
                LocalDateTime.now(),
                mensagem,
                null
        );
    }
}
