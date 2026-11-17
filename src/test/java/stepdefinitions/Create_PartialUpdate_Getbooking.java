package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class Create_PartialUpdate_Getbooking {

    String token;
    int bookingId;
    Response response;
    Map<String, String> credentials;
    Map<String, Object> createbookingData;
    Map<String, Object> updatebookingData;

    @Given("I have valid authentication credentials")
    public void setCredentials() {
        credentials = new HashMap<>();
        credentials.put("username", "admin");
        credentials.put("password", "password123");

    }

    @When("I generate an authentication token")
    public void generatetoken() {
        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when().post("/auth");

        token = response.jsonPath().getString("token");
        System.out.println("Generated Token: " + token);
    }

    @Then("the authentication token should be generated")
    public void tokenvalidation() {
        Assert.assertNotNull(token, "Token should not be null");
        Assert.assertFalse(token.isEmpty(), "Token should not be empty");
    }

    @Given("the booking API base URI is configured")
    public void configurebaseuri() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }

    @Given("I have a valid booking details")
    public void createbookingpayload() {
        createbookingData=new HashMap<>();

        createbookingData.put("firstname", "Ratan");
        createbookingData.put("lastname", "Tata");
        createbookingData.put("depositpaid", true);
        createbookingData.put("totalprice", 478);

        Map<String, String> bookingdates = new HashMap<>();
        bookingdates.put("checkin", "2026-05-20");
        bookingdates.put("checkout", "2026-06-17");
        createbookingData.put("bookingdates", bookingdates);
        createbookingData.put("additionalneeds", "Lunch");

    }

    @When("I send a POST request to create a booking")
    public void createbooking() {
        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(createbookingData)
                .when().post("/booking");
        response.prettyPrint();
    }

    @Then("the booking ID should be generated")
    public void validatebookingid() {
        bookingId = response.jsonPath().getInt("bookingid");
        try {
            Assert.assertTrue(
                    bookingId > 0,
                    "Booking ID was not generated"
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        System.out.println("Generated bookingid :" + bookingId);

    }

    @Given("I have a valid existing booking details")
    public void partialupdatepayload() {
        updatebookingData =new HashMap<>();
        updatebookingData.put("firstname", "Ratan Navel");
    }

    @When("I send a PATCH request to update a booking")
    public void partialupdate() {
        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(updatebookingData)
                .cookie("token",token)
                .when().patch("/booking/" + bookingId);
        response.prettyPrint();
    }

    @Then("the response status code should be {int}")
    public void verifystatuscode(int statuscode) {
        Assert.assertEquals(response.getStatusCode(), statuscode, "Status code mismatch");
    }


    @When("I send a GET request using the existing booking ID")
    public void getbooking() {
        response = RestAssured.given()
                .when().get("/booking/ " + bookingId);
        response.prettyPrint();
    }

    @Then("the booking details should match the updated data")
    public void validatebookingdetails()
    {
        Assert.assertEquals(response.jsonPath().getString("firstname"),updatebookingData.get("firstname"));

    }
}

