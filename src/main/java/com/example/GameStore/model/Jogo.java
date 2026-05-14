package com.example.GameStore.model;

import jakarta.persistence.*;

public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idJogo;

    private String titulo;

    private String genero;

    private Double preco;

    private Integer classificacaoindicativa;

    private String descricao;

    @ManyToOne
    @JoinColumn (name = "idDesenvolvedora")
    private Desenvolvedora desenvolvedora;



}
