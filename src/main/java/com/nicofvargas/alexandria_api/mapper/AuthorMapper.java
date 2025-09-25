package com.nicofvargas.alexandria_api.mapper;

import com.nicofvargas.alexandria_api.dto.request.AuthorRequest;
import com.nicofvargas.alexandria_api.dto.response.AuthorResponse;
import com.nicofvargas.alexandria_api.dto.response.AuthorShortResponse;
import com.nicofvargas.alexandria_api.entity.AuthorEntity;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public AuthorEntity toEntity(AuthorRequest authorRequest) {
        AuthorEntity authorEntity = new AuthorEntity();

        authorEntity.setFirstName(authorRequest.getFirstName());
        authorEntity.setLastName(authorRequest.getLastName());
        authorEntity.setBirthDate(authorRequest.getBirthDate());
        authorEntity.setNationality(authorRequest.getNationality());
        authorEntity.setBiography(authorRequest.getBiography());

        return authorEntity;
    }

    public AuthorResponse toResponse(AuthorEntity authorEntity) {
        AuthorResponse authorResponse = new AuthorResponse();

        authorResponse.setId(authorEntity.getId());
        authorResponse.setFirstName(authorEntity.getFirstName());
        authorResponse.setLastName(authorEntity.getLastName());
        authorResponse.setBirthDate(authorEntity.getBirthDate());
        authorResponse.setNationality(authorEntity.getNationality());
        authorResponse.setBiography(authorEntity.getBiography());

        return authorResponse;
    }

    public AuthorShortResponse toShortResponse(AuthorEntity authorEntity) {
        AuthorShortResponse authorShortResponse = new AuthorShortResponse();

        authorShortResponse.setId(authorEntity.getId());
        authorShortResponse.setFirstName(authorEntity.getFirstName());
        authorShortResponse.setLastName(authorEntity.getLastName());

        return authorShortResponse;
    }
}
