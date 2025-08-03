package com.raphael.pessoas.pessoa.dto;

import jakarta.validation.constraints.*;

public record PessoaRequest(
        @NotBlank(message = "pessoa.nome.vazio")
        @Size(min = 3, max = 20, message = "pessoa.nome.tamanho")
        String nome,
        @NotNull(message = "pessoa.idade.nulo")
        @Min(value = 18, message = "pessoa.idade.menor")
        @Max(value = 99, message = "pessoa.idade.maior")
        Integer idade
) {
}
