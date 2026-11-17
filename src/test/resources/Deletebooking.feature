Feature: Deleting the Booking
  Background:
    Given the booking API base URI is configured

    @CreateBooking @DeleteBooking
    Scenario: Create a booking , delete it and then retrieve the deleted booking details

      Given I have valid authentication credentials
      And I have a valid booking details

      When  I generate an authentication token
      Then the authentication token should be generated


      When I send a POST request to create a booking
      Then the response status code should be 200
      And the booking ID should be generated

      When I send a DELETE request using the generated booking ID and authentication token
      Then the response status code should be 201
      And the booking should be deleted successfully

      When I send a GET request using the deleted booking ID
      Then the response status code should be 404

