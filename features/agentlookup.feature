@agent1
Feature: Seraching agents
Scenario Outline: Search agents with valid zipcode
Given user is in home page
When user login with valid details as "rjsudharsen2004@gmail.com" and "sudharsen" 
And user enters valid zipcode as "78731"
Then system displays the agent in particular state 

@agent2
Scenario Outline: Search agents with invalid zipcode
Given user in home page
When user login with details as "rjsudharsen2004@gmail.com" and "sudharsen"
And user enters invalid zipcode as "wertygv"
Then system display message as not avaiable

@agent3
Scenario Outline: Search agents with valid lastname
Given user in HOME page
When user login with DETAILS as "rjsudharsen2004@gmail.com" and "sudharsen"
And user enters last name as "Taylor"
Then system show the particular agent
 

