package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

public class APIBaseTest {

    @BeforeClass
    public void setup() {

        String baseUrl = ConfigReader.getProperty("base_url");

        if (baseUrl == null || baseUrl.isEmpty()) {
            throw new RuntimeException("❌ base_url is missing in config.properties");
        }

        RestAssured.baseURI = baseUrl;

        System.out.println(RestAssured.baseURI);
    }
}