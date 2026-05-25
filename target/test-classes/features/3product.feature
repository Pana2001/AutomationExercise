@product
Feature: Product Module

Scenario: Search product using keywords
Given user is on product page  
When user searches through keyword 
Then product must be displayed

Scenario: Verify product details 
Given user is on product page
When user opens prduct details 
Then product information should be displayed 

Scenario: Add product to cart
Given user is on product page
When user adds product to cart 
Then product should be added to cart 

Scenario: Verify product category filtering
Given user is on product page 
When user selects product category 
Then product information should be displayed accordingly 
