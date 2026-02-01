Feature: Amzon order page


Background:
Given User login with existing user login
Given user ina Amazon login page
When user enter the username
And  user enter the password 
And user enter click the submit button
Then user navigate to Oder page




Scenario: check on previous page 
When  user click on previous order link
Then user click on pervious order page 

Scenario: check on Open order 
When  user click on open oder link
Then user click on open oder page

Scenario: check on Cancle order page 
When  user click on cancel order link
Then user click on cancel order page