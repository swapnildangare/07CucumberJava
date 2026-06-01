Feature: Test login functionality

  Scenario Outline: Check login is successful with valid creditional
    Given browser is open with website
    And user is on login page of website
    When user enters correct <username> and <password>
    And user clicks on login button
    Then is navigated to the home page of website

    Examples: 
      | username | password |
      | swapnil  |    12345 |
      | Ragav    |    12345 |
