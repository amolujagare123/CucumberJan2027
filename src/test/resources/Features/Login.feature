Feature: all login scenarios

  Background: open browser
    Given I open the browser
    And I maximize it

  @valid @login
  Scenario: to test the functionality of login button for valid input
    Given I am on login page
   # When I enter correct username and password
    When I enter username as "amolujagare@gmail.com" and password as "admin123"
    And I click on login button
    Then I should go to dashboard


    @invalid @login
  Scenario: to test the functionality of login button for valid input
    Given I am on login page
    #When I enter incorrect username and password
    When I enter username as "rwerere" and password as "rererer"
    And I click on login button
    Then I should stay on login page

      @blank @login
  Scenario: to test the functionality of login button for valid input
    Given I am on login page
   # When I enter blank username and password
    When I enter username as "" and password as ""
    And I click on login button
    Then I should stay on login page


