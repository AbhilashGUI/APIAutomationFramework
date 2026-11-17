Feature: Partial Update the booking
  Background:
    Given the booking API base URI is configured

    @Createbooking @Partialudpatebooking
      Scenario: Create the booking, partial update it and then retrieve the updated booking details

      Given I have valid authentication credentials
      And I have a valid booking details

      When I generate an authentication token
      Then the authentication token should be generated

      When I send a POST request to create a booking
      Then the response status code should be 200
      And the booking ID should be generated

      Given I have a valid existing booking details
      When I send a PATCH request to update a booking
      Then the response status code should be 200


      When I send a GET request using the existing booking ID
      Then the response status code should be 200
      And the booking details should match the updated data

