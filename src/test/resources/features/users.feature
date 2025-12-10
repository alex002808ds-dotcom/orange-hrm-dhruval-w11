Feature: Users

  @smoke @regression
  Scenario: Admin should add a user successfully
    Given the admin is on the login page
    When the admin enters username "admin"
    And the admin enters password "admin123"
    And the admin clicks on the login button
    And the admin navigates to the Admin System Users page
    And the admin clicks on Add User button
    And the admin fills the Add User form with role "Admin", employee "Qwerty", status "Disabled"
    And the admin saves the new user
    Then a success message "Successfully Saved" should be displayed

  @sanity @regression
  Scenario: Search the created user and verify it exists
    Given the admin is on the login page
    When the admin enters username "admin"
    And the admin enters password "admin123"
    And the admin clicks on the login button
    And the admin navigates to the Admin System Users page
    And the admin searches for username "Admin5010" with role "ESS" and status "Disabled"
    Then the user "abcd1234" should be displayed in search results

  @sanity @regression
  Scenario: Admin should delete a user successfully
    Given the admin is on the login page
    When the admin enters username "admin"
    And the admin enters password "admin123"
    And the admin clicks on the login button
    And the admin navigates to the Admin System Users page
    And the admin searches for username "FMLName" with role "ESS" and status "Enabled"
    And the admin selects user "FMLName" from the result
    And the admin deletes the user "FMLName"
    Then the user "FMLName" should not exist in the system

  @regression4
  Scenario Outline: Search the user and verify the message Record Found
    Given the admin is on the login page
    When the admin enters username "admin"
    And the admin enters password "admin123"
    And the admin clicks on the login button
    And the admin navigates to the Admin System Users page
    And the admin searches for username "<username>" with role "<userRole>" and status "<status>"
    And the admin enters employee name "<employeeName>"
    And the admin clicks the search button
    Then the system should show message "(1) Record Found"
    And the user "<username>" should be displayed in search results

    Examples:
      | username       | userRole | status   | employeeName   |
      | Admin          | Admin    | Enabled  | Paul Collings  |
      | Cassidy.Hope   | ESS      | Enabled  | Cassidy Hope   |
      | Nina.Patel     | ESS      | Enabled  | Nina Patel     |
      | Odis.Adalwin   | Admin    | Enabled  | Odis Adalwin   |



