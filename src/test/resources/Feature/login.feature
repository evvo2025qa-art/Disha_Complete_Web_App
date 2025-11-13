@Login
Feature: Login to the Disha Application
Scenario: Login using valid cred

Given navigate to the valid url
When  enter valid email and password
And click the login button
Then check the page is navigated to dashboard
Then get the detailed ATP

