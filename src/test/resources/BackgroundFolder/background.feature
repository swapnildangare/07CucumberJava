Feature: Check home page functionality

  Background: user is logged in
    Given user is on login2 page
    When user enters username2 and password2
    And clicks on login2 button
    Then user is navigated to the homepage2

  Scenario: check logout link
    When useer clicks on welcome link
    Then logout link is displayed

  Scenario: verify quick launch toolbar is present
    When user clicks on dashboard link
    Then quick launch toolbar is displayed
