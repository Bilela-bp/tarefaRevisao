package com.example.GameStore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AvaliacaoRequestDTO(

        @NotNull(message = "a nota não pode ser nula")
        @Positive
        Double nota,


        String comentario
) {
}
