@auto1
Feature: Booking
Scenario Outline: Entering a invalid zip
Given user is in home page to login
When he enters valid mailid as "rjsudharsen2004@gmail.com"
And he enters valid pass as "sudharsen"
And he selects auto quote
And he enters invalid zip "345678rfgnfgj" and mail "rjsudharsen2004@gmail.com" and vehicle "Truck"
Then system display error

@auto2
Scenario Outline: Entering a invalid age
Given user in home page to start
When he types mail "rjsudharsen2004@gmail.com"
And he types password "sudharsen"
And he selects autoquote from dropdown
And he enters valid zip "78381" and mail "rjsudharsen2004@gmail.com" and vehicle "Car"
And he enters invalid age "6666" and gender "Male" and driving record "Fair"
Then system display age as error

@auto3
Scenario Outline: Making a purchase
Given user visits website
When he enters emailid as "rjsudharsen2004@gmail.com"
And he enters password as "sudharsen"
And he selects auto quote to process
And he enters zipcode "78731" and emailid "rjsudharsen2004@gmail.com" and vehicle "Car"
And he enters age "21" and gender "Male" and Type "Fair"
And he enters year "1999" and make and model and finanace as "Own"
And user enters card number as "1234 2345 3456 4567 " and expiry as "02" and "06"
Then user completes purchase quote


@auto4
Scenario Outline: Attempt a purchase with invalid details
Given user logged in
When he selects auto quote from dropdown selection
And he enters Zip and Mail and Vehicle
And he selects invalid age , gender and type
And he enters year,make,model and finance
And user enters invalid cardnumber details
Then system displays purchase failed 

@auto5
Scenario Outline: User able to start new quote after entering details
Given user is in start page 
When he logged in and enters getinstantquote details
When he enters Instant Auto Quote
When he enters Instant Auto Quote Last
Then system displays to create new quote

