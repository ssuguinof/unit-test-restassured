package br.com.automacaoapi.config;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {

    @BeforeAll
    static void configureRestAssured() {
        RestAssured.baseURI = ApiConfig.baseUri();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
