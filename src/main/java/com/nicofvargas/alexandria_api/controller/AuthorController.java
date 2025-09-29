package com.nicofvargas.alexandria_api.controller;

import com.nicofvargas.alexandria_api.dto.request.AuthorRequest;
import com.nicofvargas.alexandria_api.dto.response.AuthorResponse;
import com.nicofvargas.alexandria_api.service.iAuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/authors")
public class AuthorController {
    private final iAuthorService authorService;

    @Autowired
    public AuthorController(iAuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@Valid @RequestBody AuthorRequest authorRequest) {
        AuthorResponse authorResponse = authorService.createAuthor(authorRequest);

        URI location = URI.create("/api/v1/authors/"+authorResponse.getId());

        return ResponseEntity.created(location)
                .body(authorResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = authorService.deleteAuthorById(id);

        if(deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> searchById(@PathVariable Long id) {
        Optional<AuthorResponse> authorResponse = authorService.findAuthorById(id);

        return authorResponse
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<AuthorResponse>> searchAll(Pageable pageable) {
        Page<AuthorResponse> authors = authorService.findAllAuthors(pageable);

        return ResponseEntity.ok(authors);

    }

    @GetMapping("/search-by-country")
    public ResponseEntity<Page<AuthorResponse>> searchByCountry(@RequestParam String country, Pageable pageable) {
        Page<AuthorResponse> authors = authorService.searchByCountry(country, pageable);

        return ResponseEntity.ok(authors);
    }

    @GetMapping("/search-by-name")
    public ResponseEntity<Page<AuthorResponse>> searchByName(@RequestParam String name, Pageable pageable) {
        Page<AuthorResponse> authors = authorService.searchAuthorsByName(name, pageable);

        return ResponseEntity.ok(authors);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> update(@PathVariable Long id, @Valid @RequestBody AuthorRequest authorRequest) {
        Optional<AuthorResponse> authorResponse = authorService.updateAuthor(id, authorRequest);

        return authorResponse
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    //futuras implementaciones
    //un solo endpoint de busqueda con multiples parametros ej: ?country&&name
    //para eso actualizar repository, interfaz de service y service de author.
}
