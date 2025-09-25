package com.nicofvargas.alexandria_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotBlank(message = "El titulo no puede estar vacio.")
    private String title;

    @NotBlank(message = "El ISBN no puede estar vacio.")
    private String isbn;

    private String synopsis;

    @NotNull(message = "La fecha de publicación no puede estar vacia.")
    @PastOrPresent(message = "La fecha de publicación debe ser una fecha pasada o presente.")
    private LocalDate publicationDate;

    @NotBlank(message = "El publisher no puede estar vacio.")
    private String publisher;

    @NotBlank(message = "El libro debe tener al menos un idioma.")
    private String language;

    //relaciones
    //el frontend debe consumir los endpoint de autor para crear uno
    //antes de cargar un libro
    @NotNull(message = "El autor no puede estar vacio.")
    private Long authorId;
    //aca lo mismo el frontend debe cargar id de generos
    //o crear uno nuevo si no existe
    @NotEmpty(message = "El libro debe tener al menos un genero.")
    private Set<Long> genreIds;
}
