@RP
Feature: validating the Roles and Permission module
Scenario: Navigate to the Roles and Permission page and Get teh details

Given navigate to the valid url
When  enter valid email and password
And click the login button
Then click the RP button on the left panel 
When get the title of the page 
When click the add new role button and check the Navigation 
Then get the current page Title and URL for the RP module


