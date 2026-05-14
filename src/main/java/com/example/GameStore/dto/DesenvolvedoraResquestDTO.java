package com.example.GameStore.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.beans.XMLEncoder;

public record DesenvolvedoraResquestDTO(

        @NotBlank (message = "O nome do Jogo não pode estar vazio")
        String nome,

        @NotBlank(message = "O país é obrigatório")
        String pais,

     @Min(value = 1972, message = "O ano de Lançamento não pode ser inferior a 1972")
     @Max(value = 2026,  message = "O ano de Lançamento não pode ser maior ao ano atual")
     Integer anoFundacao
) {
}
