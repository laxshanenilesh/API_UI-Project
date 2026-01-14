package API_Logic;

import static io.restassured.RestAssured.*;
import ConfigManager.ConfigManager;
import io.restassured.response.Response;

public class LogoutAPI {

    public Response logout() {

        return given()
            .baseUri(ConfigManager.get("api.base.url"))
        .when()
            .post("/logout");
    }
}
