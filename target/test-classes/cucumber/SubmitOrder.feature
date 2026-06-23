
Feature: Purchase the order from Ecommerce Website

Background:
Given I landed on Ecommerce Page

Scenario Outline: Positive Test
  Given Logged in with username <name> and password <password>
  When I add product <productName> to cart
  And Checkout <productName> and submit the order
  Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
  
  Examples:
  | name            | password | productName |
  | ammuu@gmail.com | Ammuu123 | ZARA COAT 3 | 



