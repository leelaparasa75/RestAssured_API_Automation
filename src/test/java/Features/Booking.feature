Feature: Booking API
  Scenario: Create a booking successfully
    Given  I have booking details
    When I send a post request to create booking
    Then Verify he status code should be 200