
Feature: Login
  As a user I want to be able to login successfully and see proper errors if login fails.

  Background:
    Given I am on the login page

  Scenario Outline: Negative login shows error
    When I login with email "<email>" and password "<password>"
    Then I should see a login error containing "<message>"

    Examples:
      | email                 | password   | message               |
      | invalid@example.com   | wrongPass  | Invalid credentials   |
      |                       | wrongPass  | Email is required     |
      | valid@example.com     |            | Password is required  |

  Scenario: Successful login with valid credentials
    When I login with email "${loginUser}" and password "${loginPass}"
    Then I should be logged in successfully
