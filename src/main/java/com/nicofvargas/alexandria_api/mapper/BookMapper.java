package com.nicofvargas.alexandria_api.mapper;

import com.nicofvargas.alexandria_api.dto.request.BookRequest;
import com.nicofvargas.alexandria_api.dto.response.AuthorShortResponse;
import com.nicofvargas.alexandria_api.dto.response.BookResponse;
import com.nicofvargas.alexandria_api.dto.response.GenreResponse;
import com.nicofvargas.alexandria_api.entity.BookEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class BookMapper {

    private final AuthorMapper authorMapper;
    private final GenreMapper genreMapper;

    @Autowired
    public BookMapper(AuthorMapper authorMapper, GenreMapper genreMapper) {
        this.authorMapper = authorMapper;
        this.genreMapper = genreMapper;
    }

    public BookEntity toEntity(BookRequest bookRequest) {
        BookEntity bookEntity = new BookEntity();

        bookEntity.setTitle(bookRequest.getTitle());
        bookEntity.setIsbn(bookRequest.getIsbn());
        bookEntity.setSynopsis(bookRequest.getSynopsis());
        bookEntity.setPublicationDate(bookRequest.getPublicationDate());
        bookEntity.setPublisher(bookRequest.getPublisher());
        bookEntity.setLanguage(bookRequest.getLanguage());

        return bookEntity;
    }

    public BookResponse toResponse(BookEntity bookEntity) {

        BookResponse bookResponse = new BookResponse();

        bookResponse.setId(bookEntity.getId());
        bookResponse.setTitle(bookEntity.getTitle());
        bookResponse.setIsbn(bookEntity.getIsbn());
        bookResponse.setSynopsis(bookEntity.getSynopsis());
        bookResponse.setPublicationDate(bookEntity.getPublicationDate());
        bookResponse.setPublisher(bookEntity.getPublisher());
        bookResponse.setLanguage(bookEntity.getLanguage());

        Optional.ofNullable(bookEntity.getAuthor())
                .map(authorMapper::toShortResponse)
                .ifPresent(bookResponse::setAuthor);

        Set<GenreResponse> genreResponses = Optional.ofNullable(bookEntity.getGenres())
                        .map(genres -> genres.stream()
                                .map(genreMapper::toResponse)
                                .collect(Collectors.toSet()))
                                .orElse(Collections.emptySet());

        bookResponse.setGenres(genreResponses);

        return bookResponse;


    }

}
