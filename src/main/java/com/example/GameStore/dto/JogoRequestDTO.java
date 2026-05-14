package com.example.GameStore.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record JogoRequestDTO(

         @NotBlank(message = "O titulo não pode ser nulo")
         String titulo,

         @NotBlank(message = "O genero não pode ser nulo")
         String genero,

         @Positive
         Double preco,

         @Max(value = 18, message = "O campo de classificação não pode ser nulo")
         Integer classificacaoindicativa,

         @NotBlank(message = "A descrição não pode fica em branco")
         String descricao

) {
}
