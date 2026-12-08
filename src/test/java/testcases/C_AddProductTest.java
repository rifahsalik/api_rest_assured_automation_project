package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import payloads.AddProductToCartPayload;
import utility.ConfigReader;

public class C_AddProductTest extends A_BaseTest {

    @Test
    public void addProductToCart() {
        AddProductToCartPayload payload = new AddProductToCartPayload();
        payload.setUserId(1);
        payload.setProductId(1);
        payload.setQuantity(2);

        logger.info("Adding product to cart...");
        createdCartId = given()
            .contentType(ContentType.JSON)
            .body(payload)
        .when()
            .post(ConfigReader.getProperty("cartEndpoint"))
        .then()
            .statusCode(201)
            .log().all()
            .extract().path("id");
    }
}