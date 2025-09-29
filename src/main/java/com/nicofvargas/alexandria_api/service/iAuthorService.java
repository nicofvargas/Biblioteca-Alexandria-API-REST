package com.nicofvargas.alexandria_api.service;

import com.nicofvargas.alexandria_api.dto.request.AuthorRequest;
import com.nicofvargas.alexandria_api.dto.response.AuthorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface iAuthorService {

    AuthorResponse createAuthor(AuthorRequest authorRequest);

    Page<AuthorResponse> findAllAuthors(Pageable pageable);

    Optional<AuthorResponse> findAuthorById(Long id);

    Optional<AuthorResponse> updateAuthor(Long id, AuthorRequest authorRequest);

    Page<AuthorResponse> searchAuthorsByName(String name, Pageable pageable);

    Page<AuthorResponse> searchByCountry(String country, Pageable pageable);

    boolean deleteAuthorById(Long id);
}
