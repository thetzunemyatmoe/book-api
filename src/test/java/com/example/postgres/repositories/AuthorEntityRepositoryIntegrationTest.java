package com.example.postgres.repositories;


import com.example.postgres.TestDataUtil;
import com.example.postgres.domain.entities.AuthorEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class AuthorEntityRepositoryIntegrationTest {

    private AuthorRepository underTest;

    @Autowired
    public AuthorEntityRepositoryIntegrationTest(AuthorRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatAuthorCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createdTestAuthorB();

        underTest.save(authorEntity);


        Optional<AuthorEntity> result  = underTest.findById(authorEntity.getId());
//
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(authorEntity);
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        AuthorEntity authorEntityA = TestDataUtil.createdTestAuthorA();
        AuthorEntity authorEntityB = TestDataUtil.createdTestAuthorB();
        AuthorEntity authorEntityC = TestDataUtil.createdTestAuthorC();

        underTest.save(authorEntityA);
        underTest.save(authorEntityB);
        underTest.save(authorEntityC);


        Iterable<AuthorEntity> result = underTest.findAll();
        assertThat(result).hasSize(3).containsExactly(authorEntityA, authorEntityB, authorEntityC);


    }
//
    @Test
    public void testThatAuthorCanBeUpdated() {
        AuthorEntity authorEntityA = TestDataUtil.createdTestAuthorA();
        underTest.save(authorEntityA);

        authorEntityA.setName("New name");

        underTest.save(authorEntityA);

        Optional<AuthorEntity> result = underTest.findById(authorEntityA.getId());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(authorEntityA);
    }
//
    @Test
    public void testThatAuthorCanBeDeleted() {
        AuthorEntity authorEntityA = TestDataUtil.createdTestAuthorA();
        underTest.save(authorEntityA);

        underTest.delete(authorEntityA);

        Optional<AuthorEntity> result = underTest.findById(authorEntityA.getId());

        assertThat(result).isEmpty();
    }


    @Test
    public void testThatGetAuthorsWithAgeLessThan() {
        AuthorEntity testAuthorEntityA = TestDataUtil.createdTestAuthorA();
        AuthorEntity testAuthorEntityB = TestDataUtil.createdTestAuthorB();
        AuthorEntity testAuthorEntityC = TestDataUtil.createdTestAuthorC();

        underTest.save(testAuthorEntityA);
        underTest.save(testAuthorEntityB);
        underTest.save(testAuthorEntityC);

        Iterable<AuthorEntity> results = underTest.ageLessThan(50);

        assertThat(results).hasSize(2);

    }


    @Test
    public void testThatGetAuthorsWithAgeGreaterThan() {

        AuthorEntity testAuthorEntityA = TestDataUtil.createdTestAuthorA();
        AuthorEntity testAuthorEntityB = TestDataUtil.createdTestAuthorB();
        AuthorEntity testAuthorEntityC = TestDataUtil.createdTestAuthorC();

        underTest.save(testAuthorEntityA);
        underTest.save(testAuthorEntityB);
        underTest.save(testAuthorEntityC);

        Iterable<AuthorEntity> reusults = underTest.findAuthorsWithAgeGreaterThan(50);
        assertThat(reusults).containsExactly(testAuthorEntityA);

    }


}
