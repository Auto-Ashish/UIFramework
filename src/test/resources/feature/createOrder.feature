Feature: Create flipkart order

  @login2
  Scenario: create e2e order
    Given user opens the application
    Then user enters search keyword "macbook"
    Then user gets the list of all items