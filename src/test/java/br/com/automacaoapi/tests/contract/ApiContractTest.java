package br.com.automacaoapi.tests.contract;

import br.com.automacaoapi.config.BaseApiTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

@Tag("contract")
class ApiContractTest extends BaseApiTest {

    @Test
    void shouldMatchPostsListContract() {
        given()
            .when()
            .get("/posts")
            .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/posts-schema.json"));
    }

    @Test
    void shouldMatchPostContract() {
        given()
            .pathParam("postId", 1)
            .when()
            .get("/posts/{postId}")
            .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test
    void shouldMatchCommentsListContract() {
        given()
            .pathParam("postId", 1)
            .when()
            .get("/posts/{postId}/comments")
            .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/comments-schema.json"));
    }

    @Test
    void shouldMatchCreatedPostContract() {
        given()
            .contentType("application/json")
            .body("{\"title\":\"API test\",\"body\":\"Created by Rest Assured\",\"userId\":1}")
            .when()
            .post("/posts")
            .then()
            .statusCode(201)
            .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test
    void shouldMatchUpdatedPostContract() {
        given()
            .contentType("application/json")
            .pathParam("postId", 1)
            .body("{\"id\":1,\"title\":\"Updated API test\",\"body\":\"Updated by Rest Assured\",\"userId\":1}")
            .when()
            .put("/posts/{postId}")
            .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test
    void shouldMatchDeletedPostContract() {
        given()
            .pathParam("postId", 1)
            .when()
            .delete("/posts/{postId}")
            .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/empty-object-schema.json"));
    }
}
