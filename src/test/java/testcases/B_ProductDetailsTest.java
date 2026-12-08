package testcases;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import org.testng.annotations.Test;
import utility.ConfigReader;

public class B_ProductDetailsTest extends A_BaseTest {

    @Test
    public void getProductDetails() {
        logger.info("Fetching product details...");
        given()
            .pathParam("id", ConfigReader.getProperty("productId"))
        .when()
            .get(ConfigReader.getProperty("productEndpoint"))
        .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("productSchema.json"))
            .log().all();
    }
}