@DJ
Feature: verify the Datajob Module 
Scenario: Navigate to Data job Module and Get the Title

Given navigate to the valid url
When  enter valid email and password
And click the login button
Then click the DataJob button and Navigate to the DataJob Module
When get the details of the page with Current URL and current page Title 
Then capture all the data job details 
