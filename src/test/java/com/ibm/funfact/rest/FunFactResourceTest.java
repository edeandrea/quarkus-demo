package com.ibm.funfact.rest;

import static io.restassured.RestAssured.get;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;

import com.ibm.funfact.ai.FunFactService;

@QuarkusTest
class FunFactResourceTest {
    @InjectMock
    FunFactService funFactService;

    @Test
    void shouldReturnFunFactForKnownFruit() {
        when(this.funFactService.getFunFact("Apple"))
          .thenReturn("Apples are the only fruit that can float on water because 25% of their volume is air!");

        var response = get("/fun-facts/{name}", "Apple")
                .then()
                .extract().response();

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("fruitName")).isEqualTo("Apple");
        assertThat(response.jsonPath().getString("funFact")).isNotBlank();
    }
}
