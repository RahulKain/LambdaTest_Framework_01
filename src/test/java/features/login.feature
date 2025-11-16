Feature: User Authentication

  Scenario: TC-AUTH-002 - Successful User Login
    Given the user is on the Login page
    When the user enters a valid email and password
    And clicks the Login button
    Then the user should be redirected to the "My Account" dashboard



  Scenario: TC-AUTH-003 - Login Failure with Invalid Credentials

    When the user enters a valid email and an invalid password
    And clicks the Login button
    Then an error message "Warning: No match for E-Mail Address and/or Password." should be displayed