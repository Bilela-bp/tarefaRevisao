package com.example.GameStore.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class AvaliacaoJogo {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Long Id;
    private Double nota;
    private  String comentario;

    private Jogo jogo;
}
