Feature: Search and Place the Order for Products
@OffersPage
Scenario Outline: Search Experience for product in both Home and Offers Page
Given User is on the GreenKart landing page
When User searches with shortname as <Name> and extracted actual product name 
Then User searches with same <Name> shortname in the Offers page 
And User verifies that product name in Offers page is same as landing page
Examples:
| Name |
| Tom  |
| Beet |
| Pot  |
| Caul |