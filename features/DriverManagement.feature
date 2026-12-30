Feature:RouteIQ Driver Management

Background:
Given user is on the RouteIQ login page
When user enters organization code "orgCode"
And user enters work email "workEmail"
And  user enters password "password"
When user clicks the Sign-in button
And user clicks on the launch operation in hub page

@driver @positive
Scenario: Verify Driver Management page
When user opens the Driver Management page
Then drivers page should be displayed
And driver management buttons should be displayed

@driver @positive
Scenario: Add driver with valid details
When user opens the Driver Management page
And user clicks the Add Driver button
Then add driver form should be displayed
When user enters valid driver details
And user clicks the submit driver button
Then driver name should be listed

@driver @negative
Scenario Outline: Add driver with invalid details
When user opens the Driver Management page
And user clicks the Add Driver button
Then add driver form should be displayed
When user enters driver details with "<field>" as "<value>"
And user clicks the submit driver button
Then driver validation message "<error>" should be shown
Examples: 
| field     | value      | error                              |
| name      |            | Please fill out this field         |
| mobile    | 98765      | Enter valid 10-digit Indian mobile |
| emergency | 12345      | Enter valid 10-digit Indian mobile |
| dob       | 01-01-2090 |                                    |
| aadhaar   | 12345      |                                    |
| licence   | @@@        |                                    |
| expiry    | 01-01-2020 |                                    |
| terminal  |            |                                    |
| corridor  |            |                                    |

@driver @positive @edit
Scenario: Edit the name of a newly added driver 
 When user opens the Driver Management page
 And user clicks the Add Driver button
 Then add driver form should be displayed
 When user enters valid driver details
 And user clicks the submit driver button
 Then driver name should be listed 
 When user selects the checkbox of the added driver 
 And user clicks the Edit button
 Then edit driver form should be displayed
 When user changes the driver name
 And user clicks the Save Changes button
 Then updated driver name should be listed 
 
 @driver @positive @delete
 Scenario: Delete a newly added driver
 When user opens the Driver Management page
 And user clicks the Add Driver button
 Then add driver form should be displayed
 When user enters valid driver details
 And user clicks the submit driver button
 Then driver name should be listed 
 When user selects the checkbox of the added driver 
 And user clicks the Delete button
 And delete confirmation popup should show the driver name 
 When user clicks OK on the popup
 Then deleted driver should not be listed 
 
 @driver @negative @delete
 Scenario: Cancel the driver delete
 When user opens the Driver Management page
 And user clicks the Add Driver button
 Then add driver form should be displayed
 When user enters valid driver details
 And user clicks the submit driver button
 Then driver name should be listed
 When user selects the checkbox of the added driver 
 And user clicks the Delete button
 And user clicks Cancel on the popup
 Then driver name should be listed 
 
 @driver @positive @tabs
 Scenario Outline: Driver status tabs are clickable
 When user opens the Driver Management page
 And user clicks the "<tab>" tab
 Then "<tab>" tab should be selected 
 
 Examples:
| tab         |
| All         |
| Available   |
| On route    |
| Off shift   |
| Unavailable |

@driver @positive @zone
Scenario Outline: Zone filter options are clickable
When user opens the Driver Management page
And user selects "<zone>" from the Zone filter
Then "<zone>" should be selected in the Zone filter

Examples:
| zone        |
| All Zones   |
| Mumbai      |
| Vashi sector|
| Thane       | 
| pune        |

@driver @positive @shift
Scenario Outline: Shift filter options are clickable
When user opens the Driver Management page
And user selects "<shift>" from the Shift filter
Then "<shift>" should be selected in the Shift filter 

Examples:
| shift      |
| ALL Shifts |
| MORNING    |
| AFTERNOON  |
| NIGHT      |

