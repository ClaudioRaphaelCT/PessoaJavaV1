package com.raphael.pessoas.pessoa.utils;

import com.raphael.pessoas.pessoa.dto.GlobalPessoaResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MessagesResponses {
    private final MessageSourceGlobalResponses messageGlobalResponse;

    public <T> GlobalPessoaResponse<T> inserirSucesso(T pessoa) {
        return messageGlobalResponse.getMensagemPessoa("pessoa.inserida.sucesso", pessoa);
    }

    public <T> GlobalPessoaResponse<T> buscarTodasPessoas(T pessoa, Object... args) {
        return messageGlobalResponse.getMensagemPessoa("pessoa.visualizar.todas.sucesso", pessoa, args);
    }

    public <T> GlobalPessoaResponse<T> buscarPessoaId(T pessoa, Object... args) {
        return messageGlobalResponse.getMensagemPessoa("pessoa.visualizar.id.sucesso", pessoa, args);
    }

    public <T> GlobalPessoaResponse<Void> excluirPessoaId(Object... args) {
        return messageGlobalResponse.getMensagemVoid("pessoa.excluir.id.sucesso", null, args);
    }

    public <T> GlobalPessoaResponse<Void> atualizarPessoaId(Object... args) {
        return messageGlobalResponse.getMensagemVoid("pessoa.atualizar.id.sucesso", null, args);
    }

}
