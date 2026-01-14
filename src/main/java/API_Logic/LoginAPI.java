package API_Logic;

import static io.restassured.RestAssured.*;
import ConfigManager.ConfigManager;
import io.restassured.response.Response;

public class LoginAPI {

    public Response login(String user, String pass) {

        Response res =
            given()
                .baseUri(ConfigManager.get("api.base.url"))
                .header("Content-Type", "application/json")
                .body("{\"username\":\""+user+"\",\"password\":\""+pass+"\"}")
            .when()
                .post("/login");

        return res;
    }
}
