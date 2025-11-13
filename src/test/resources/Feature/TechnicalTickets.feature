@TC
Feature: verify the Technical Tickets
Scenario: Verify the navigation of Technical tickets page

Given navigate to the valid url
When  enter valid email and password
And click the login button
Then click the TC button on Left Panel
When capture the current TC Page Headers 
Then Capture the Current title and URL for the TC page 
