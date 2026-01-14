package API_Logic;

import static io.restassured.RestAssured.*;

import ConfigManager.ConfigManager;
import io.restassured.response.Response;

public class AuthAPI {

    public Response login(String user, String pass) {
        return given()
                .contentType("application/json")
                .body("{\"username\":\""+user+"\",\"password\":\""+pass+"\"}")
                .post(ConfigManager.get("api.base.url") + "/login");
    }

    public Response logout() {
        return given().post(ConfigManager.get("api.base.url") + "/logout");
    }
}