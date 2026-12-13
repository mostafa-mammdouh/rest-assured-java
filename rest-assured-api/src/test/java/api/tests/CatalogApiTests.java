package api.tests;

import api.base.ApiTestBase;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public final class CatalogApiTests extends ApiTestBase {
    @DataProvider
    public Object[][] books() {
        return new Object[][] {
            {"moon", "Moonlight Atlas"},
            {"river", "River of Paper"}
        };
    }

    @Test(dataProvider = "books")
    public void returnsBookById(String id, String title) {
        Response response = catalog.findBook(id);

        assertEquals(response.statusCode(), 200);
        assertEquals(response.jsonPath().getString("id"), id);
        assertEquals(response.jsonPath().getString("title"), title);
    }

    @Test
    public void returnsNotFoundForAnUnknownBook() {
        assertEquals(catalog.findBook("unknown").statusCode(), 404);
    }
}
