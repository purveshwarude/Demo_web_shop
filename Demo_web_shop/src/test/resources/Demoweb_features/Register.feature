Feature: User Registration
Scenario: verify user can create acoount successfully 

Given user launched demoshop website and click on register
When user enter personal details
And user enter password for demoshop
And user click on register
Then registration should be successfully done