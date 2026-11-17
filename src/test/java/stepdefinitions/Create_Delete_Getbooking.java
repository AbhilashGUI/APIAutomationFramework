package stepdefinitions;

import io.restassured.response.Response;


import java.util.Map;

public class Create_Delete_Getbooking {

    String token;
    int bookingId;
    Response response;
    Map<String,String> credentials;
    Map<String,Object> bookingData;




        /**@Given("I have valid authentication credentials")
        public void setCredentials()
        {
            credentials=new HashMap<>();
            credentials.put("username","admin");
            credentials.put("password","password123");
        }

    @When("I generate an authentication token")
    public void generatetoken()
    {

        response=RestAssured.given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when().post("/auth");

        token=response.jsonPath().getString("token");
        System.out.println("Generated token:"+token);

    }

    @Then("the authentication token should be generated")
    public void validtoken()
    {
        Assert.assertNotNull(token,"Token should not be null");
        Assert.assertFalse(token.isEmpty(),"Token should not be empty");
    }


    @Given("the booking API base URI is configured")
    public void configureBaseURI() {

        RestAssured.baseURI =
                "https://restful-booker.herokuapp.com";
    }

    @Given("I have a valid booking details")
    public void createBookingPayload() {

        bookingData = new HashMap<>();

        bookingData.put("firstname", "Abhilash");
        bookingData.put("lastname", "Sharma");
        bookingData.put("totalprice", 256);
        bookingData.put("depositpaid", true);

        Map<String, String> bookingDates = new HashMap<>();

        bookingDates.put("checkin", "2026-11-20");
        bookingDates.put("checkout", "2026-11-25");

        bookingData.put("bookingdates", bookingDates);
        bookingData.put("additionalneeds", "Breakfast");
    }

    @When("I send a POST request to create a booking")
    public void createBooking() {

        response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(bookingData)
                .when()
                .post("/booking");

        response.prettyPrint();
    }


    @Then("the booking ID should be generated")
    public void validateBookingID() {

        bookingId = response.jsonPath().getInt("bookingid");

        try {
            Assert.assertTrue(
                    bookingId > 0,
                    "Booking ID was not generated"
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        System.out.println("Generated Booking ID: " + bookingId);
    }


            @When("I send a DELETE request using the generated booking ID and authentication token")
            public void deletebooking()
            {
                response=RestAssured.given()
                        .contentType(ContentType.JSON)
                        .cookie("token",token)
                        .when().delete("/booking/" + bookingId);
                response.prettyPrint();
            }

            @Then("the booking should be deleted successfully")
            public void validatebookingdeletion()
            {
                Assert.assertEquals(response.asString().trim(),"Created","Booking deletion was successful");
            }




    @When("I send a GET request using the deleted booking ID")
    public void getBooking() {

        response = RestAssured
                .given()
                .when()
                .get("/booking/" + bookingId);

        response.prettyPrint();

    }

    @Then("the response status code should be {int}")
    public void bookingdetails(int statusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                statusCode,
                "Status code mismatch"
        );
    }**/
    }


