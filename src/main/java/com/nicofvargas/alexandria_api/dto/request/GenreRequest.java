package com.nicofvargas.alexandria_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenreRequest {

    @NotBlank(message = "El nombre del genero no puede estar vacio.")
    private String name;
}
