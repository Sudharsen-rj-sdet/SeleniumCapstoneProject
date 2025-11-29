@login1
Feature: Login user
Scenario Outline: Login with valid values
Given user is in login npage
When he enters email as "rjsudharsen2004@gmail.com"
And password as "sudharsen"
And when he selects details
Then system displays the details of user
@login2
Scenario Outline: Login with invalid values
Given user in login page
When he enters invalid email as "testing@@@@gmail.com"
And invalid password as "!@#$%^"
And when he click details
Then system displays the error message