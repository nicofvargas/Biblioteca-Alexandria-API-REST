package com.nicofvargas.alexandria_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorRequest {
    @NotBlank(message = "El nombre no puede estar vacio.")
    private String firstName;
    @NotBlank(message = "El apellido no puede estar vacio.")
    private String lastName;
    @NotNull(message = "La fecha de nacimiento no puede estar vacia.")
    @Past(message = "La fecha de nacimiento debe ser una fecha pasada.")
    private LocalDate birthDate;
    @NotBlank(message = "La nacionalidad no puede estar vacia.")
    private String nationality;
    private String biography;
}
