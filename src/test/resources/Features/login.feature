#Author: Namarashimmhan
@SmokeScenario
Feature: Featuer to test the login funcationallity

  @SmokeTest
  Scenario: Check login is successsfull woth valid credentials
    Given user is on login page
    When user enters username and password
    And click on login button
    Then user is navigate to the home page


