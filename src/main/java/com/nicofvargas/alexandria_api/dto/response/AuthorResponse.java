package com.nicofvargas.alexandria_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String country;
    private String biography;

    //relacion
}
