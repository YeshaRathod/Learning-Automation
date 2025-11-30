Feature: Login

  Scenario:
Verify search suggestion page

    Given I open chromebrowser and enter URL "https://tutorialsninja.com/demo/"
    When I enter "iPhone" in search textbox
    And I click on search button
    Then verify that search suggestion page should be open
