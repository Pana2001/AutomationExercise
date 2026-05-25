@contactus
Feature: Contact Module 

Scenario: Submit contact form with valid data 
Given user is on contact us page 
When user enters contact details 
And submits contact form 
Then contact form should be submitted successfully 

Scenario: Verify success message 
Given user submits contact form 
When contact form is submitted 
Then success message should be displayed

Scenario: Upload file in contact form 
Given user is on contact page 
When user uploads file 
Then file should be uploaded successfully 
