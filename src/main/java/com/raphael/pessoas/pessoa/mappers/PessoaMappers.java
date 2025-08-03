package com.raphael.pessoas.pessoa.mappers;

import com.raphael.pessoas.pessoa.dto.PessoaRequest;
import com.raphael.pessoas.pessoa.dto.PessoaResponse;
import com.raphael.pessoas.pessoa.model.Pessoa;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PessoaMappers {
    Pessoa toEntity(PessoaRequest request);

    @Mapping(source = "nome", target = "nome")
    PessoaResponse toDTO(Pessoa response);

    List<PessoaResponse> toDTOList(List<Pessoa> pessoaList);
}
