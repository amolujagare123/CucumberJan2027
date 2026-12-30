Feature: bookings scenarios

# 1
  @starverify @booking
  Scenario Outline: Verify user can only view the result by selected property class
    Given I am on default locations search result screen
    When I select option for stars as <stars>
    Then I verify system displays only <stars> hotels on search result
    Examples:
      | stars   |
    #  | 5 stars |
     | 4 stars |
    #  | 3 stars |


#2
  @maxAmount @booking
  Scenario: check the hotel prices are below a certain amount
    Given I am on default locations search result screen
    Then I verify system displays all hotels within "5000" amount


#3
  @hotelsSearch @booking
  Scenario: verify given hotel is present in the list
    Given I am on default locations search result screen
    Then I verify "Rooms Canacona" is within the search result
