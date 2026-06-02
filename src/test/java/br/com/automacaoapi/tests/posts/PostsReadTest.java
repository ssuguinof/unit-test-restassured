package br.com.automacaoapi.tests.posts;

import br.com.automacaoapi.config.BaseApiTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.empty;

@Tag("read")
class PostsReadTest extends BaseApiTest {

    @Test
    void shouldListPosts() {
        given()
            .when()
            .get("/posts")
            .then()
            .statusCode(200)
            .body("", hasSize(100));
    }

    @Test
    void shouldGetPostById() {
        given()
            .pathParam("postId", 1)
            .when()
            .get("/posts/{postId}")
            .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", not(empty()));
    }

    @Test
    void shouldFilterPostsByUser() {
        given()
            .queryParam("userId", 1)
            .when()
            .get("/posts")
            .then()
            .statusCode(200)
            .body("", hasSize(10))
            .body("userId", everyItem(equalTo(1)));
    }

    @Test
    void shouldReturnNotFoundForUnknownPost() {
        given()
            .pathParam("postId", 9999)
            .when()
            .get("/posts/{postId}")
            .then()
            .statusCode(404);
    }
}
