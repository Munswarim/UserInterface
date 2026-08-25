Feature: User Interface help form

  Scenario: Help form can be hidden
    Given User navigates to homepage
    Then Welcome page is open
    When User clicks the HERE link
    And User hides help form
    Then Help form content is hidden
