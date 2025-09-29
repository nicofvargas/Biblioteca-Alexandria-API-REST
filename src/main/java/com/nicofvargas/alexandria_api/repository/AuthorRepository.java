package com.nicofvargas.alexandria_api.repository;

import com.nicofvargas.alexandria_api.entity.AuthorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {
    Page<AuthorEntity> findByCountry(String country, Pageable pageable);

    Page<AuthorEntity> findByFirstName(String name, Pageable pageable);
}
