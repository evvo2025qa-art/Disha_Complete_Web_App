@ATP
Feature: Validating the ATP module 
Scenario: Get the details of ATP module 


Given navigate to the valid url
When  enter valid email and password
And click the login button
Then click the ATP button from the left panel
When get the Header from the ATP module 
Then get the current title and header on the ATP module 
