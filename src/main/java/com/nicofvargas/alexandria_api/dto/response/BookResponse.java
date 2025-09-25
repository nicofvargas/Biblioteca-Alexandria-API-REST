package com.nicofvargas.alexandria_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponse {

    private Long id;
    private String title;
    private String isbn;
    private String synopsis;
    private LocalDate publicationDate;
    private String publisher;
    private String language;

    //relaciones
    private AuthorShortResponse author;
    private Set<GenreResponse> genres;
}
