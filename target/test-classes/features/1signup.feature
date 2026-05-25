@signup
Feature: Signup Module

	Scenario: Register user with valid details
	Given user is on register page
	When user enters name
	And enters email
	And clicks on register button
	Then user gets to account creation form

	Scenario: Register user with existing email
	Given user is on register page 
	When user enters existing email
	And clicks on register button 
	Then user gets email existed messsage

	Scenario: Verify validation message
	Given user in on register page
	When user clicks on signup button without entering name and email
	Then user gets fill fields message

	Scenario: Verify successful account creation 
	Given user is on register page
	When user clicks on signup button entering name and email
	And adds additional information
	And clicks on create account
	Then user gets account created message