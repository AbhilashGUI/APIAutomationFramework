Feature: Booking API Automation
  Background:
    Given the booking API base URI is configured

  @CreateBooking
  Scenario: Create a booking and retrieve booking details

    Given I have a valid booking details
    When  I send a POST request to create a booking
    Then the response status code should be 200
    And the booking ID should be generated

    When I send a GET request using the generated booking ID
    Then the response status code should be 200
    And the booking details should match the submitted data



