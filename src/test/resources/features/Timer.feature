Feature: User Interface timer

  Scenario: Timer starts from zero
    Given User navigates to homepage
    When User clicks the HERE link
    Then Timer starts from "00:00:00"
