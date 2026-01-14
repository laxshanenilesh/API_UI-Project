package API_Logic;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CartAPI {

    public Response placeOrder(String body) {

        Response res = given()
                .contentType("application/json")
                .body(body)
        .when()
                .post("/addtocart");
             
        // 🔥 Console Print
        System.out.println("===== API REQUEST =====");
        System.out.println(body);

        System.out.println("===== API RESPONSE =====");
        System.out.println(res.asString());
        System.out.println("Status Code: " + res.getStatusCode());

        return res;
    }

    public Response navigateHome() {
        Response res = given().when().get("/");
        System.out.println("Home API Status: " + res.getStatusCode());
        return res;
    }
}
