package CRUD;

import Base.BaseTest;
import Endpoints.APIConstants;
import Payloads.Booking;
import Payloads.BookingResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TC_Integration_Negative extends BaseTest {

    String token;
    String bookingid;
    String bookingidfrompojo;

    // Get a Token - Extract the Token

    private static final Logger log = LogManager.getLogger(TC_Integration_Negative.class);


    // Create a Booking
    @Test(groups = "P0")
    public void testCreateBooking() throws JsonProcessingException {
        token = getToken();
        assertThat(token).isNotNull().isNotEmpty();

        req.basePath(APIConstants.CREATE_BOOKING);
        res = RestAssured.given().spec(req)
                .when().body(payloadManager.createpayload()).post();
        var = res.then().log().all();
        jsonPath = JsonPath.from(res.asString());
        var.statusCode(201);

        //direct extraction from json
        bookingid = jsonPath.getString("bookingid");

        //bookingresponse class
        BookingResponse bookingresponse = payloadManager.JsonTobookingresponse(res.asString());
        bookingidfrompojo = bookingresponse.getBookingid().toString();
        log.info("This is my bookingid: " + bookingidfrompojo);
        assertThat(bookingid).isNotNull().isNotEmpty();
    }
        //Update the Booking with Token and Booking ID
        @Test(groups = "P0",dependsOnMethods = "testCreateBooking")
        public void testupdatebooking() throws JsonProcessingException {
            req.basePath(APIConstants.UPDATE_BOOKING+ "/" +bookingid);
            res=RestAssured.given().spec(req).cookie("token",token).when().body(payloadManager.updatebookingpayload()).put();
            var=res.then().log().all();
            var.statusCode(200);

            Booking bookingresponse= payloadManager.JsonTobooking(res.asString());
            assertThat(bookingresponse.getFirstname()).isEqualTo("Abhilash").isNotNull();
            assertThat(bookingresponse.getLastname()).isNotNull();
            assertThat(bookingresponse.getDepositpaid()).isNotNull();
            assertThat(bookingresponse.getBookingdates().getCheckin()).isNotNull();
            assertThat(bookingresponse.getBookingdates().getCheckout()).isNotEmpty();

    }
        @Test(groups = "P0",dependsOnMethods = {"testupdatebooking"})
        public void testdeletebooking()
        {
            req.basePath(APIConstants.UPDATE_BOOKING+ "/" +bookingid).cookie("token",token);
            res=RestAssured.given().spec(req).when().delete();
            var=res.then().log().all();
            var.statusCode(201);
        }

        @Test(groups ="P0",dependsOnMethods = {"testdeletebooking"})
        public void fetchdeletebooking()
        {
            req.basePath(APIConstants.UPDATE_BOOKING+ "/" +bookingid);
            res=RestAssured.given().spec(req).when().get();
            var=res.then().log().all();
            var.statusCode(404);
        }
}





