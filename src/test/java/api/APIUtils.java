package api.utils;

import io.restassured.response.Response;

public class APIUtils {

    public static void validateResponse(Response response) {

        if (response.getStatusCode() != 200) {
            throw new RuntimeException("API Failed");
        }

        if (response.getTime() > 3000) {
            throw new RuntimeException("Slow API");
        }
    }
}