@register1
Feature: Registering user
Scenario Outline: User registers with valid details
Given when user is in account page
When he enters  firstname "Sam"
And enter lastname "Hilfigers"
And enter date of birth as "02/07/2001"
And enter email 
And enter mailing address "Majestic"
And enter city "Birmingham"
And select state as "Alabama"
And enter postcode "35212"
And enter password "jerry@123"
Then system displays successful account creation page

@register2
Scenario Outline: User registers with invalid details 
Given when user in create new page
When he enters invalid firstname "123456tghj" 
And enter invalid lastname as "4edfghu8" 
And enter invalid dob as "21/80/12344" 
And enter invalid mail 
And enter invalid mailing address as "3ewsxcvhikrtghjk"
And enter invalid city as "karur" 
And select invalid state as "Texas" 
And enter invalid pincode as "rfgbnji" 
And enter invalid password as "vbgftb@@@@" 
Then system display the error message as invalid credentials


