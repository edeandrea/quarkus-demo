package com.ibm.fruit.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.inject.Inject;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class FruitRepositoryTest {

    @Inject
    FruitRepository fruitRepository;

    @Test
    void shouldFindFruitByName() {
      assertThat(fruitRepository.findByName("Apple"))
                .isPresent()
                .hasValueSatisfying(f -> {
                    assertThat(f.getName()).isEqualTo("Apple");
                    assertThat(f.getDescription()).isNotBlank();
                });
    }

    @Test
    void shouldReturnEmptyForUnknownFruit() {
      assertThat(fruitRepository.findByName("NonExistent")).isEmpty();
    }
}
