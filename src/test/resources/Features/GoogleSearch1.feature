Feature: Feature to test Goofgle search fucntion

  Scenario: Validate google search is wokring
    Given Browser is open
    When user is on google searcch page
    And hit enter
    Then user is navigate to search result
