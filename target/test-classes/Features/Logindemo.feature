@SmokeTest
Feature: Test Login Funciton

  Scenario Outline: Check login is success
    Given browser is open on new page
    And user is on new login page
    When user enter <username> and <password> new
    And user click new login
    Then user is navigate to the new home page

    Examples: 
      | username           | password |
      | rahulshettyacademy | learning |
