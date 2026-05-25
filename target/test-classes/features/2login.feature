@login
Feature: Login Module

Scenario: Login with valid credentials
Given user is on login page 
When user enters valid username and password 
And clicks on login button 
Then user must login successfully 

Scenario: Login with invalid credentials
Given user is on login page 
When user enters invalid username and password 
And clicks on login button 
Then user must get error message  

Scenario: Verify Logout functionality
Given user is logged in 
When user clicks on logout button 
Then user must logout successfully 

Scenario: Verify login error messages
Given user is on login page 
When user clicks on signup button without entering username and password 
Then user must get fill fields message