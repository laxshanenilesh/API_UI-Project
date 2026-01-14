package API_Logic;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ContactAPI {

    public Response sendContactMessage(String email, String name, String message) {

        String payload = "{\n" +
                "\"email\":\"" + email + "\",\n" +
                "\"name\":\"" + name + "\",\n" +
                "\"message\":\"" + message + "\"\n" +
                "}";

        System.out.println("===== API REQUEST BODY =====");
        System.out.println(payload);

        Response response =
                given()
                    .header("Content-Type", "application/json")
                    .body(payload)
                .when()
                    .post("https://api.demoblaze.com/contact");

        System.out.println("===== API RESPONSE =====");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        return response;
    }
}
