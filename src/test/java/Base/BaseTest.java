package Base;

import Actions.AssertActions;
import Endpoints.APIConstants;
import Modules.PayloadManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public static RequestSpecification req;
    public static Response res;
    public static ValidatableResponse var;
    public static AssertActions actions;
    public static PayloadManager payloadManager;
    public static JsonPath jsonPath;

    @BeforeMethod(alwaysRun = true)
    public void setconfig() {
        // Reset the Rest Assured Base URLs
        // Base URL
        // Content Type - ALL

        System.out.println("I'm able to run");
        payloadManager = new PayloadManager();
        actions = new AssertActions();
        req = RestAssured.given()
                .baseUri(APIConstants.BASE_URL)
                .contentType(ContentType.JSON);
    }

    public String getToken() throws JsonProcessingException {
        req = RestAssured.given().baseUri(APIConstants.BASE_URL).basePath("/auth");
        String payload = payloadManager.createauthpayload();
        res= req.contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post();

        jsonPath = new JsonPath(res.asString());
        return jsonPath.getString("token");

    }

}

