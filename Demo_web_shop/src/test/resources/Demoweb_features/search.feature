Feature: Search Product 
Scenario: verify relevant results appear when user enter product name 

Given user launch demoweb website
And search box is visible
When user Enter product name in search box
And user click on search
Then relevant result should appear