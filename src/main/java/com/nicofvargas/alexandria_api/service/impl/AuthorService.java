package com.nicofvargas.alexandria_api.service.impl;

import com.nicofvargas.alexandria_api.dto.request.AuthorRequest;
import com.nicofvargas.alexandria_api.dto.response.AuthorResponse;
import com.nicofvargas.alexandria_api.entity.AuthorEntity;
import com.nicofvargas.alexandria_api.mapper.AuthorMapper;
import com.nicofvargas.alexandria_api.repository.AuthorRepository;
import com.nicofvargas.alexandria_api.service.iAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AuthorService implements iAuthorService {
    private final AuthorMapper authorMapper;
    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }


    @Override
    @Transactional
    public AuthorResponse createAuthor(AuthorRequest authorRequest) {
        return authorMapper.toResponse(authorRepository.save(authorMapper.toEntity(authorRequest)));
    }

    @Override
    @Transactional(readOnly=true)
    public Page<AuthorResponse> findAllAuthors(Pageable pageable) {
        Page<AuthorEntity> authorResponsePage = authorRepository.findAll(pageable);

        return authorResponsePage
                .map(authorMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AuthorResponse> findAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(authorMapper::toResponse);

    }

    @Override
    @Transactional
    public Optional<AuthorResponse> updateAuthor(Long id, AuthorRequest authorRequest) {
        Optional<AuthorEntity> authorEntity = authorRepository.findById(id);
        //terminar implementacion
        return authorEntity.map(author -> {
            author.setFirstName(authorRequest.getFirstName());
            author.setLastName(authorRequest.getLastName());
            author.setBirthDate(authorRequest.getBirthDate());
            author.setCountry(authorRequest.getCountry());
            author.setBiography(authorRequest.getBiography());
            return authorMapper.toResponse(authorRepository.save(author));
        });
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AuthorResponse> searchAuthorsByName(String name, Pageable pageable) {
        Page<AuthorEntity> authorEntityPage = authorRepository.findByFirstName(name, pageable);

        return authorEntityPage
                .map(authorMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AuthorResponse> searchByCountry(String country, Pageable pageable) {
        Page<AuthorEntity> authorEntityPage = authorRepository.findByCountry(country, pageable);

        return authorEntityPage
                .map(authorMapper::toResponse);
    }

    @Override
    @Transactional
    public boolean deleteAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(author -> {
                    authorRepository.delete(author);
                    return true;
                })
                .orElse(false);
    }
}
