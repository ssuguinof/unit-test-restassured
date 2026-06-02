package br.com.automacaoapi.tests.comments;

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
class CommentsReadTest extends BaseApiTest {

    @Test
    void shouldListCommentsFromPost() {
        given()
            .pathParam("postId", 1)
            .when()
            .get("/posts/{postId}/comments")
            .then()
            .statusCode(200)
            .body("", hasSize(5))
            .body("postId", everyItem(equalTo(1)))
            .body("email", everyItem(not(empty())));
    }
}
