package com.ibm.fruit.rest;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

import io.restassured.http.ContentType;

@QuarkusTest
class FruitResourceTest {

    @Test
    void shouldListAllFruits() {
        var response = get("/fruits")
                .then()
                .extract().response();

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getList("name", String.class))
                .isNotEmpty()
                .contains("Apple", "Banana", "Cherry");
    }

    @Test
    void shouldCreateFruit() {
        var response = given()
                .contentType(ContentType.JSON)
                .body("{\"name\": \"Kiwi\", \"description\": \"A small fuzzy brown fruit with green flesh\"}")
                .when().post("/fruits")
                .then()
                .extract().response();

        assertThat(response.statusCode()).isEqualTo(201);
        assertThat(response.header("Location")).contains("/fruits/Kiwi");
    }

    @Test
    void shouldGetFruitByName() {
        var response = get("/fruits/{name}", "Apple")
                .then()
                .extract().response();

        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.jsonPath().getString("name")).isEqualTo("Apple");
        assertThat(response.jsonPath().getString("description")).isNotBlank();
    }

    @Test
    void shouldReturn404ForUnknownFruit() {
        var response = get("/fruits/{name}", "NonExistent")
                .then()
                .extract().response();

        assertThat(response.statusCode()).isEqualTo(404);
    }
}
