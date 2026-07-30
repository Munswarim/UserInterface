Feature: User Interface registration flow

  Scenario: User can reach the third card with valid data
    Given User navigates to homepage
    Then Welcome page is open
    When User clicks the HERE link
    Then Card 1 is open
    When User submits valid login info
    Then Card 2 is open
    When User selects 3 random interests and uploads avatar
    Then Card 3 is open
