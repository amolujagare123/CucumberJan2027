Feature: registration scenarios


  @userReg
  Scenario:  to test the functionality of submit button for valid input
    Given I am on user registration page
    When I enter below details
      | Nadeem | nadeedm@gmail.com | 67676767676 | pune | xyz |
    And I click on submit button
    Then I user should be submitted


  @userSub
  Scenario Outline:  to test the functionality of subscribe button for valid input
    Given I am on user subscription page
    When I enter <name> , <email> , <contact> , <city>
    And I click on subscribe button
    Then I user should be subscribed
    Examples:
      | name   | email                   | contact    | city      |
      | Nadeem | nadeem.test@example.com | 9876543210 | Pune      |
      | Priya  | priya.test@example.com  | 9823456781 | Mumbai    |
      | Rahul  | rahul.test@example.com  | 9765432182 | Nashik    |
      | Sneha  | sneha.test@example.com  | 9012345673 | Nagpur    |
      | Arjun  | arjun.test@example.com  | 8899776654 | Bengaluru |