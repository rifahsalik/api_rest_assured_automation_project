package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import utility.ConfigReader;

public class D_DeleteProductTest extends A_BaseTest {

    @Test
    public void deleteProductFromCart() {
        logger.info("Deleting cart ID: " + createdCartId);
        given()
            .pathParam("id", createdCartId)
        .when()
            .delete(ConfigReader.getProperty("cartEndpoint") + "/{id}")
        .then()
            .statusCode(200)
            .log().all();
    }
}