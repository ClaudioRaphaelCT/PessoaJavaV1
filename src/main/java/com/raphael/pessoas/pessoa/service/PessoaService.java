package com.raphael.pessoas.pessoa.service;

import com.raphael.pessoas.pessoa.dto.GlobalPessoaResponse;
import com.raphael.pessoas.pessoa.dto.PessoaRequest;
import com.raphael.pessoas.pessoa.dto.PessoaResponse;
import com.raphael.pessoas.pessoa.exceptions.NotFoundException;
import com.raphael.pessoas.pessoa.mappers.PessoaMappers;
import com.raphael.pessoas.pessoa.model.Pessoa;
import com.raphael.pessoas.pessoa.repository.PessoaRepository;
import com.raphael.pessoas.pessoa.utils.MessagesResponses;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PessoaService {
    private final PessoaRepository repository;
    private final PessoaMappers mappers;
    private final MessagesResponses messagesResponses;

    public GlobalPessoaResponse<PessoaResponse> inserir(PessoaRequest request) {
        var pessoa = mappers.toEntity(request);
        pessoa = repository.save(pessoa);
        var response = mappers.toDTO(pessoa);
        return messagesResponses.inserirSucesso(response);
    }

    public GlobalPessoaResponse<List<PessoaResponse>> buscarTodas() {
        List<Pessoa> pessoaList = repository.findAll();
        var response = mappers.toDTOList(pessoaList);
        return messagesResponses.buscarTodasPessoas(response);
    }

    public GlobalPessoaResponse<PessoaResponse> buscarId(Long id) {
        var pessoa = repository.findById(id).orElseThrow(() -> new NotFoundException("pessoa.id.inexistente"));
        var response = mappers.toDTO(pessoa);
        return messagesResponses.buscarPessoaId(response, id);
    }

    public GlobalPessoaResponse<Void> excluirId(Long id) {
        repository.findById(id).orElseThrow(() -> new NotFoundException("pessoa.id.inexistente"));
        repository.deleteById(id);
        return messagesResponses.excluirPessoaId(id);
    }

    public GlobalPessoaResponse<Void> atualizar(Long id, PessoaRequest request) {
        var pessoa = repository.findById(id).orElseThrow(() -> new NotFoundException("pessoa.id.inexistente"));
        pessoa.setNome(request.nome());
        pessoa.setIdade(request.idade());
        repository.save(pessoa);
        return messagesResponses.atualizarPessoaId(id);
    }
}
