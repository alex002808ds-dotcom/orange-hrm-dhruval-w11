Feature: Login Feature
  In order to access restricted areas
  As an Admin user
  I want to login with valid credentials

  @sanity @regression
  Scenario: Admin should login successfully
    Given the user is on the login page
    When the user enters username "admin"
    And the user enters password "admin123"
    And the user clicks the login button
    Then the user should see the dashboard

  @smoke @regression
  Scenario: Verify that logo displays on home page
    Given the user is on the login page
    When the user enters username "admin"
    And the user enters password "admin123"
    And the user clicks the login button
    Then the logo should be displayed on the home page

  @regression
  Scenario: User should logout successfully
    Given the user is on the login page
    When the user enters username "admin"
    And the user enters password "admin123"
    And the user clicks the login button
    And the user clicks on My Account
    And the user clicks on Logout
    Then the login panel should be visible

  @regression
  Scenario Outline: Verify error messages for invalid login
    Given the user is on the login page
    When the user enters username "<username>"
    And the user enters password "<password>"
    And the user clicks the login button
    Then an error message "<errorMessage>" should be displayed

    Examples:
      | username          | password | errorMessage        |
      |                   |          | Required            |
      |                   | test123  | Required            |
      | test123@gmail.com |          | Required            |
      | Dhruval            | Dhruv123 | Invalid credentials |



