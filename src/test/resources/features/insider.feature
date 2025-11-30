Feature: Insider Career Page Automation

  Scenario: Validate QA jobs listing and redirection
    Given the user visits Insider homepage
    When the user navigates to Careers page
    Then locations, teams, and life at Insider sections should be visible
    When the user filters QA jobs in Istanbul
    Then QA job list should be visible
    And all jobs should have correct QA role details
    When the user clicks View Role
    Then the user should be redirected to the Lever application page
