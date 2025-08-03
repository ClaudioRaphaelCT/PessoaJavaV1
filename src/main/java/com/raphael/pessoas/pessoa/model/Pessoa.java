package com.raphael.pessoas.pessoa.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pessoas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime dataCriacao;
    private String nome;
    private Integer idade;

    @PrePersist
    protected void setDataCriacao() {
        this.dataCriacao = LocalDateTime.now();
    }
}
