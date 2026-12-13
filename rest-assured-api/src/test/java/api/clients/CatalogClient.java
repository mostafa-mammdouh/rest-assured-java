package api.clients;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public final class CatalogClient {
    private final String baseUrl;

    public CatalogClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response findBook(String id) {
        return given().baseUri(baseUrl).get("/api/books/{id}", id);
    }
}
