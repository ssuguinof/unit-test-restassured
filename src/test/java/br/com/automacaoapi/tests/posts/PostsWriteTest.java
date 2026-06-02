package br.com.automacaoapi.tests.posts;

import br.com.automacaoapi.config.BaseApiTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Tag("write")
class PostsWriteTest extends BaseApiTest {

    @Test
    void shouldCreatePost() {
        given()
            .contentType("application/json")
            .body("{\"title\":\"API test\",\"body\":\"Created by Rest Assured\",\"userId\":1}")
            .when()
            .post("/posts")
            .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("title", equalTo("API test"))
            .body("body", equalTo("Created by Rest Assured"))
            .body("userId", equalTo(1));
    }

    @Test
    void shouldUpdatePost() {
        given()
            .contentType("application/json")
            .pathParam("postId", 1)
            .body("{\"id\":1,\"title\":\"Updated API test\",\"body\":\"Updated by Rest Assured\",\"userId\":1}")
            .when()
            .put("/posts/{postId}")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("title", equalTo("Updated API test"))
            .body("body", equalTo("Updated by Rest Assured"))
            .body("userId", equalTo(1));
    }

    @Test
    void shouldDeletePost() {
        given()
            .pathParam("postId", 1)
            .when()
            .delete("/posts/{postId}")
            .then()
            .statusCode(200);
    }
}
