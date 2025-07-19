Feature: login Validation
  Background:
    Given i am in the login page
  @regression
  Scenario: login with valid username  & valid password
#    Given i am in the login page
#    When  login with valid username and valid password
    When  login with valid username "Admin" and valid password "admin123"
    Then  successful login

    @regression
    Scenario: login with invalid username & invalid password
#      Given i am in the login page
#      When login with invalid username and valid password
      When login with invalid username "admin2" and valid password "admin6"
      Then login failed

      @sanity
      Scenario Outline: login with multiple credebtails
        When login with a <username> & a <password>
        Then successful login or unsuccessful login
        Examples:
          | username | password |
          | Admin    | admin123 |
          | Admin    | admin45  |
          | asw      | 123      |
