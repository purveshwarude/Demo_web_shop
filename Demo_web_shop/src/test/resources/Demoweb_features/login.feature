Feature: Login Functionality 

Background:
Given user launched demoshop website and click on login

Scenario: verify login successfull when user enter valid email and password
When user enter registered email
And user enter registered password
And user click on rememberme checkbox
And user click on loginbutton
Then login should be successfully done


Scenario: verify after enter invalid email and passwords error message should get display
When user enter email
And user enter password
And user click on checkbox
And user click on loginbtn
Then error message should get display