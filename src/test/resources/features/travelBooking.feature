Feature: Flight Search and Booking Automation
  As a user
  I want to search for flights and complete a booking
  So that I can verify the booking confirmation

  @TC_01
  Scenario: Successful flight search and booking with cheapest flight selection
    Given User navigates to BlazeDemo homepage
    When User selects departure and destination cities
    And User searches for available flights
    Then User should see list of available flights
    When User selects the cheapest flight from the results
    Then User should be navigated to flight details page
    When User fills passenger details
    And User fills additional passenger information
    And User completes the purchase
    Then Booking confirmation page should be displayed
    And User should see a confirmation ID
    When User captures and saves the confirmation ID to file
    Then Confirmation ID should be successfully saved to "confirmations.txt"
