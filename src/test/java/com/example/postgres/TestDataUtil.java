package com.example.postgres;

import com.example.postgres.domain.dto.AuthorDTO;
import com.example.postgres.domain.dto.BookDTO;
import com.example.postgres.domain.entities.AuthorEntity;
import com.example.postgres.domain.entities.BookEntity;

public final class TestDataUtil {

    private TestDataUtil() {

    }


    public static AuthorEntity createdTestAuthorA() {
        return AuthorEntity.builder()
                .name("Abigail Rose")
                .age(80)
                .build();
    }
    public static AuthorEntity createdTestAuthorB() {
        return AuthorEntity.builder()
                .name("Thomas Cronin")
                .age(44)
                .build();
    }
    public static AuthorEntity createdTestAuthorC() {
        return AuthorEntity.builder()
                .name("Jesse A Casey")
                .age(24)
                .build();
    }

    public static AuthorDTO createdTestAuthorDtoA() {
        return AuthorDTO.builder()
                .name("Jesse A Casey")
                .age(24)
                .build();
    }

    public static BookEntity createTestBookA(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(authorEntity)
                .build();
    }

    public static BookDTO createTestBookDtoA(final AuthorDTO authorDTO) {
        return BookDTO.builder()
                .isbn("978-1-2345-6789-0")
                .title("The Shadow in the Attic")
                .author(authorDTO)
                .build();
    }

    public static BookEntity createTestBookB(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-2-2345-6789-0")
                .title("Beyond the Horizon")
                .author(authorEntity)
                .build();
    }

    public static BookEntity createTestBookC(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-3-2345-6789-0")
                .title("The Last Empor")
                .author(authorEntity)
                .build();
    }
}
