package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import utility.ConfigReader;

public class A_BaseTest {
    public static final Logger logger = LogManager.getLogger(A_BaseTest.class);
    public static int createdCartId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigReader.getProperty("baseURI");
        logger.info("Base URI initialized: " + RestAssured.baseURI);
    }
}