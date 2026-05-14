package com.example.GameStore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity

public class Desenvolvedora {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDesenvolvedora;

    private String nome;

    private String pais;

    private Integer anoFundacao;
}
