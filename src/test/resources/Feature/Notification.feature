@Notification
Feature: verify the Notifications
Scenario: Verify the navigation of Notification page

Given navigate to the valid url
When  enter valid email and password
And click the login button
Then check the page is navigated to Notifications
When Click the Notification btn on Menu bar
When    get the title for Notification module
Then    get the url for Notification module