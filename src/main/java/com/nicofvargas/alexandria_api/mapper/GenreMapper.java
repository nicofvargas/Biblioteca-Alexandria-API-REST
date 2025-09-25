package com.nicofvargas.alexandria_api.mapper;

import com.nicofvargas.alexandria_api.dto.request.GenreRequest;
import com.nicofvargas.alexandria_api.dto.response.GenreResponse;
import com.nicofvargas.alexandria_api.entity.GenreEntity;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    public GenreEntity toEntity(GenreRequest genreRequest) {
        GenreEntity genreEntity = new GenreEntity();

        genreEntity.setName(genreRequest.getName());

        return genreEntity;
    }

    public GenreResponse toResponse(GenreEntity genreEntity) {
        GenreResponse genreResponse = new GenreResponse();

        genreResponse.setId(genreEntity.getId());
        genreResponse.setName(genreEntity.getName());

        return genreResponse;
    }
}
