Feature: Check Title of the Application

  Scenario: Check Title
    Given Open the browser
    When User enter the URL
    Then User verifies the "Rediff" title
   
   Scenario Outline:
Given Open the browser

When User enter the url
  
And  user enter the data '<fullName>'
And  user enter the data '<email>'
And  user click on button 

Then verifies the result 

Examples:

|fullName|
|Saquib Karim|
|Saquib|
    
