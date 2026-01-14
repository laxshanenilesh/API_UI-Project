package API_Logic;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ShopAPI {

    public Response getHome() {

        System.out.println("===== API REQUEST : GET HOME =====");

        Response res =
            given()
                .log().all()
            .when()
                .get("/")
            .then()
                .log().all()
                .extract().response();

        System.out.println("===== API RESPONSE =====");
        System.out.println("Status Code: " + res.getStatusCode());
        System.out.println("Response Body: " + res.asString());

        return res;
    }

    public Response addToCart(String body) {

        System.out.println("===== API REQUEST : ADD TO CART =====");
        System.out.println("Request Body: " + body);

        Response res =
            given()
                .contentType("application/json")
                .body(body)
                .log().all()
            .when()
                .post("/addtocart")
            .then()
                .log().all()
                .extract().response();

        System.out.println("===== API RESPONSE =====");
        System.out.println("Status Code: " + res.getStatusCode());
        System.out.println("Response Body: " + res.asString());

        return res;
    }

    public Response deleteFromCart(String body) {

        System.out.println("===== API REQUEST : DELETE FROM CART =====");
        System.out.println("Request Body: " + body);

        Response res =
            given()
                .contentType("application/json")
                .body(body)
                .log().all()
            .when()
                .post("/deleteitem")
            .then()
                .log().all()
                .extract().response();

        System.out.println("===== API RESPONSE =====");
        System.out.println("Status Code: " + res.getStatusCode());
        System.out.println("Response Body: " + res.asString());

        return res;
    }
}
