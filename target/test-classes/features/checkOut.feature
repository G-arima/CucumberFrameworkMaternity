Feature: Place the order for Products
@PlaceOrder
Scenario Outline: Search the Product add items to the cart and proceed to checkout

Given User is on the GreenKart landing page
When User searches with shortname as <Name> and extracted actual product name
And User adds "3" items of the selected product to the cart
Then User proceeds to checkout and validate <Name> in checkout page 
And verify that user has ability to apply promo code and place order in checkout page 
Examples:
| Name |
| Tom |
| Pot |

