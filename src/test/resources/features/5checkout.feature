@checkout
Feature: Checkout Module

Scenario: Proceed to checkout
Given user is logged in 
When user adds products into cart 
And user clicks on checkout 
Then checkout page should be displayed 

Scenario: Enter address details 
Given user is on checkout page 
When user enters address 
Then address should be added 

Scenario:
Verify order reviews 
Given user has added address details 
When user reviews the order 
Then order details should be details 

Scenario: Place order successfully 
Given user reviews order 
When user places order 
Then order should be placed successfully  