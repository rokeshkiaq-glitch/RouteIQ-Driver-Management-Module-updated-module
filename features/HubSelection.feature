Feature: RouteIQ Hub Selection

Background:
Given user is on the RouteIQ login page
When user enters organization code "orgCode"
And user enters work email "workEmail"
And  user enters password "password"
When user clicks the Sign-in button
Then hub selection page should be displayed

@positive
Scenario: User selects a hub and opens the dashboard
When user selects the configured hub
And user clicks on Launch Operations Dashboard button
Then operations dashboard page should be displayed
And configured hub should be shown on the dashboard
