@register @regression
Feature: User Registration
  As a new user
  I want to register on the website
  So that I can create an account

  @smoke @positive
  Scenario: Register new user with valid details
    Given I launch the browser
    When I navigate to the Automation Exercise homepage
    Then I verify that home page is visible successfully
    When I click on 'Signup / Login' button
    Then I verify 'New User Signup!' is visible
    When I enter name "Test User" and email "testuser@example.com"
    And I click 'Signup' button
    Then I verify that 'ENTER ACCOUNT INFORMATION' is visible
    When I fill all account information details
    And I select 'Sign up for our newsletter!' checkbox
    And I select 'Receive special offers from our partners!' checkbox
    And I fill all address information details
    And I click 'Create Account' button
    Then I verify that 'ACCOUNT CREATED!' is visible
    When I click 'Continue' button
    Then I verify that 'Logged in as Test User' is visible
    When I click 'Delete Account' button
    Then I verify that 'ACCOUNT DELETED!' is visible
    And I click 'Continue' button

  @negative
  Scenario: Register User with existing email
    Given I launch the browser
    When I navigate to the Automation Exercise homepage
    Then I verify that home page is visible successfully
    When I click on 'Signup / Login' button
    Then I verify 'New User Signup!' is visible
    When I enter name "Existing User" and email "existing@email.com"
    And I click 'Signup' button
    Then I verify error 'Email Address already exist!' is visible