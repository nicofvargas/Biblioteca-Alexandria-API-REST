package com.nicofvargas.alexandria_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorShortResponse {
    private Long id;
    private String firstName;
    private String lastName;
}
