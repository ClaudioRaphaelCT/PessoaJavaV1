package com.raphael.pessoas.pessoa.repository;

import com.raphael.pessoas.pessoa.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
