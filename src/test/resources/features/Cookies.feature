Feature: User Interface cookies popup

  Scenario: Cookies popup closes after acceptance
    Given User navigates to homepage
    Then Welcome page is open
    When User clicks the HERE link
    And User accepts cookies
    Then Cookies popup is closed
