Feature: login functionality for sauce-demo application

# prereq = Given
# click, send , action = When
# validation = Then
# And

  Background:
    Given user open "chrome" browser
    And user navigate "https://www.saucedemo.com"

  @positive
  Scenario: user verify successful login
    When user enter "standard_user" in username field
    And user enter "secret_sauce" in password field
    And user click "Login" button
    Then user verify "SauceDemo" Dashboard

  @negative
  Scenario Outline: user verify error msg when user provide empty username and password
    When user enter "<username>" in username field
    And user enter "<password>" in password field
    And user click "Login" button
    Then user verify error message "<errormsg>"

    @dev
    Examples:
      | username      | password     | errormsg |
      |               |              | errormsg |
      |               | abcd         | errormsg |
      | abcde         |              | errormsg |

    @qa
    Examples:
      | username      | password     | errormsg |

      | absddsa       | adfad        |          |
      | standard_user | adsfasd      |          |
      | abcd          | secret_Sauce |          |
