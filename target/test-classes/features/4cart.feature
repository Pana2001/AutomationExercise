@cart
Feature: Cart Module

Scenario: Verify cart page access
Given user is on product page
When user clicks on product
Then cart page must open

Scenario: Update product quantity
Given user adds product to cart 
When user updates product quantity
Then updated quantity should be displayed 

Scenario: Remove product from cart
Given user added product to cart 
When user removes product from cart
Then product should be removed 

Scenario: Verify total amount
Given user adds products to cart
When user opens cart page 
Then total amount should be displayed correctly 