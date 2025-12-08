Feature: Google Search

  @login
  Scenario: Search in Google
    Given user opens the application
    Then user enters search keyword "Iphone 17"
    Then user gets the list of all items