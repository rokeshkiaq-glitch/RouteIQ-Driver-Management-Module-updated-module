Feature: RouteIQ Login 

Background:
Given user is on the RouteIQ login page

@smoke @positive
Scenario: Valid user logs in, and sees the hub selection page

When user enters organization code "orgCode"
And user enters work email "workEmail"
And  user enters password "password"
When user clicks the Sign-in button
Then hub selection page should be displayed

@negative 
Scenario Outline: Invalid data does not allow login
When user enters organization code "<orgCode>"
And user enters work email "<email>"
And  user enters password "<password>"
And user clicks the Sign-in button
Then user should stay on the login page

Examples:
| orgCode      | email     |   password |
| @@           | workEmail |  password  |
| 1234         | workEmail |  password  |
| orgCode      |    @@     |  password  |
| orgCode      |  1234     |  password  |
| orgCode      | workEmail |  @@        |
| orgCode      | workEmail |  1234      |








