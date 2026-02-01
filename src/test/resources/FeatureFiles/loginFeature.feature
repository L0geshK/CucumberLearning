Feature: Launch Chrome Browser

  Scenario: Launch Chrome browser and login
    Given user launches the Chromebrowser
    When user enters login details
    Then user should be logged in successfully
