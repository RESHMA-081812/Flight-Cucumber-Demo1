Feature: Book Flight Tickets
  As a user of the flight booking website
  I want to access the platform, register or log in
  So that I can book flight tickets easily

  Background:
    Given the website is available

  Scenario: Visit the correct website
    When the user opens the flight booking website
    Then the user should be on the correct homepage

  Scenario: Validate login and signup visibility
    Given the user is on the homepage
    Then the login option should be visible
    And the signup option should be visible

  Scenario: New user gets 1 month free trial
    Given a new user "reshma" with email "reshma@example.com"
    When the user navigates to the signup section
    Then the user should see an offer for a 1-month free trial

  Scenario: Successful login displays welcome message
    Given an existing user "validUser" with password "validPass"
    When the user logs into the website with username "validUser" and password "validPass"
    Then a welcome message should be displayed

  Scenario: Unsuccessful login shows error message
    Given an existing user "validUser" with password "validPass"
    When the user logs into the website with username "badUser" and password "badPass"
    Then an error message should be displayed

  Scenario: User navigates to flight search section
    Given the user is logged in with username "validUser" and password "validPass"
    When the user clicks on the "Search Flights" option
    Then the flight search page should be displayed

  Scenario: User searches for available flights
    Given the user is on the flight search page
    When the user enters source "Bengaluru" and destination "Delhi"
    And the user selects travel date "2026-03-10"
    And the user clicks on the search button
    Then a list of available flights should be displayed

  Scenario: User proceeds to payment (logical flow)
    Given the user is logged in with username "validUser" and password "validPass"
    And the user has searched flights from "Bengaluru" to "Delhi" on "2026-03-10"
    When the user selects the first available flight
    Then the user should reach the payment step

  Scenario: Users successful payment status
    Given a booking exists for the logged-in user
    When the user completes payment successfully
    Then the payment status should be successful
    And a confirmation message should be shown to the user
    And booking details should be visible
    And the user can choose to sign out

  Scenario: After the booking, user signs out
    Given the user is currently logged in
    When the user clicks the signout option
    Then the user should be logged out and redirected to the homepage

  Scenario: User cancels the tickets (wrong details case)
    Given the user has a booking
    And the user realizes the details are incorrect for source "Delhi" destination "Delhi" and date "2025-01-01"
    When the user cancels the booking
    Then the booking should be cancelled