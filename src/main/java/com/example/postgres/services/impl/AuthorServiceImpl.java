package com.example.postgres.services.impl;

import com.example.postgres.domain.dto.AuthorDTO;
import com.example.postgres.domain.entities.AuthorEntity;
import com.example.postgres.repositories.AuthorRepository;
import com.example.postgres.services.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;


@Service
public class AuthorServiceImpl implements AuthorService {

    private AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public AuthorEntity save(AuthorEntity authorEntity) {
        return authorRepository.save(authorEntity);
    }

    @Override
    public List<AuthorEntity> findAll() {
        return StreamSupport.stream(authorRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    public Optional<AuthorEntity> findOne(Long id) {
        return authorRepository.findById(id);
    }

//

    @Override
    public boolean isExists(Long id) {
        return authorRepository.existsById(id);
    }

    @Override
    public AuthorEntity partialUpdate(Long id, AuthorEntity authorEntity) {
        authorEntity.setId(id);

        return authorRepository.findById(id).map(exisitingAuthor -> {
            Optional.ofNullable(authorEntity.getName()).ifPresent(exisitingAuthor::setName);
            Optional.ofNullable(authorEntity.getAge()).ifPresent(exisitingAuthor::setAge);

            return authorRepository.save(exisitingAuthor);
        }).orElseThrow(() -> new RuntimeException("Author does not exist"));
    }
}

