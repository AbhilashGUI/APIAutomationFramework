package Modules;

import Payloads.Auth;
import Payloads.Booking;
import Payloads.BookingResponse;
import Payloads.Bookingdates;
import Utils.FakerUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class PayloadManager {

     private final ObjectMapper objectMapper= new ObjectMapper();

     public String createpayload() throws JsonProcessingException {
         Booking booking=new Booking();
         booking.setFirstname(FakerUtil.getusername());
         booking.setLastname("Sharma");
         booking.setTotalprice(253);
         booking.setDepositpaid(true);
         booking.setAdditionalneeds("Brunch");

         Bookingdates bookingdates=new Bookingdates();
         bookingdates.setCheckin("2026-02-05");
         bookingdates.setCheckout("2026-02-12");
         booking.setBookingdates(bookingdates);

         String payload=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
         return payload;


     }

     public BookingResponse JsonTobookingresponse(String jsonString) throws JsonProcessingException {
         BookingResponse bookingResponse = objectMapper.readValue(jsonString, BookingResponse.class);
         return bookingResponse;

     }
     public Booking JsonTobooking(String jsonString) throws JsonProcessingException {
             Booking bookingResponse=objectMapper.readValue(jsonString, Booking.class);
             return bookingResponse;
         }

      public String updatebookingpayload() throws JsonProcessingException {
          Booking booking=new Booking();
          booking.setFirstname("Abhilash");
          booking.setLastname("Verma");
          booking.setTotalprice(142);
          booking.setDepositpaid(false);
          booking.setAdditionalneeds("Dinner");

          Bookingdates bookingdates=new Bookingdates();
          bookingdates.setCheckin("2026-05-15");
          bookingdates.setCheckout("2026-05-23");
          booking.setBookingdates(bookingdates);

          String payload=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
          return payload;
     }

     public String createauthpayload() throws JsonProcessingException {
         Auth auth=new Auth();
         auth.setUsername("admin");
         auth.setPassword("password123");
         return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(auth);
     }

    }


