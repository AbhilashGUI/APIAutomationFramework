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

public class Create_Update_Getbooking {

    String token;
    int bookingId;
    Response response;
    Map<String, String> credentials;
    Map<String, Object> bookingData;
    Map<String, Object> updatebookingData;

   /*** @Given("I have valid authentication credentials")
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


        token =response.jsonPath().getString("token");
        System.out.println("Generated token: "+token);
    }

    @Then("the authentication token should be generated")
    public void validtoken()
    {
        Assert.assertNotNull(token,"Token should not be null");
        Assert.assertFalse(token.isEmpty(),"Token should not be empty");
    }


    @Given("the booking API base URI is configured")
    public void configurebaseuri()
    {
        RestAssured.baseURI="https://restful-booker.herokuapp.com";
    }

    @Given("I have a valid booking details")
    public void createbookingpayload()
    {
        bookingData=new HashMap<>();
        bookingData.put("firstname","Abhilash");
        bookingData.put("lastname","Vemula");
        bookingData.put("totalprice",589);
        bookingData.put("depositpaid",true);

        Map<String,String> bookingdates=new HashMap<>();
        bookingdates.put("checkin","2026-02-14");
        bookingdates.put("checkout","2026-02-21");
        bookingData.put("bookingdates",bookingdates);
        bookingData.put("additionalneeds","Breakfast");


    }

     @When("I send a POST request to create a booking")
     public  void createbooking()
     {
         response=RestAssured.given()
                 .contentType(ContentType.JSON)
                 .body(bookingData)
                 .when().post("/booking");
         response.prettyPrint();
     }

     @Then("the booking ID should be generated")
     public void validatebookingid()
     {
         bookingId=response.jsonPath().getInt("bookingid");
         try {
             Assert.assertTrue(
                     bookingId > 0,
                     "Booking ID was not generated"
             );
         } catch (Exception e) {
             throw new RuntimeException(e);
         }

         System.out.println("Generated bookingid :"+bookingId);

     }


        @Given("I have a valid existing booking details")
        public void updatebookingpayload()
        {
            updatebookingData=new HashMap<>();
            updatebookingData.put("firstname","pramod");
            updatebookingData.put("lastname","krishna");
            updatebookingData.put("depositpaid",false);
            updatebookingData.put("totalprice",1258);


            Map<String,String> updatebookingdates=new HashMap<>();

            updatebookingdates.put("checkin","2026-05-23");
            updatebookingdates.put("checkout","2026-06-12");
            updatebookingData.put("bookingdates",updatebookingdates);
            updatebookingData.put("additionalneeds","Snacks");

        }

        @When("I send a PUT request to update the existing booking")
        public void updatebooking()
        {
            response=RestAssured.given()
                    .contentType(ContentType.JSON)
                    .body(updatebookingData)
                    .cookie("token",token)
                    .when()
                    .put("/booking/" +bookingId);
            response.prettyPrint();
        }

        @Then("the response status code should be {int}")
        public void validatestatucode(int statuscode)
        {
            Assert.assertEquals(response.getStatusCode(),statuscode,"status code mismatch");
        }

        @When("I send a GET request using the existing booking ID")
        public void getbooking()
        {
            response=RestAssured.given()
                    .when()
                    .get("/booking/ "+bookingId);

            response.prettyPrint();
        }

    @Then("the booking details should match the updated data")
    public void validateBookingDetails() {

        Assert.assertEquals(
                response.jsonPath().getString("firstname"),
                updatebookingData.get("firstname")
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastname"),
                updatebookingData.get("lastname")
        );

        Assert.assertEquals(
                response.jsonPath().getInt("totalprice"),
                updatebookingData.get("totalprice")
        );

        Assert.assertEquals(
                response.jsonPath().getBoolean("depositpaid"),
                updatebookingData.get("depositpaid")
        );

        Map<String, String> updatebookingdates =
                (Map<String, String>) updatebookingData.get("bookingdates");


        Assert.assertEquals(
                response.jsonPath().getString("bookingdates.checkin"),
                updatebookingdates.get("checkin")
        );

        Assert.assertEquals(
                response.jsonPath().getString("bookingdates.checkout"),
                updatebookingdates.get("checkout")
        );

        Assert.assertEquals(
                response.jsonPath().getString("additionalneeds"),
                updatebookingData.get("additionalneeds")
        );
    }***/
}
