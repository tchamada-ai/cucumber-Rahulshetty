Feature: Search and place the order for products



Scenario Outline: Search Experience for product search in Home page and offer page
Given User is on GreenKart landing Page
When User searched with shortname <Name> and extracted actual name of product
Then User searched for same shortname  <Name> in offer page
And Validate product name in offers page matches with landing page

Examples:
| Name |
| Tom |
| Beet |