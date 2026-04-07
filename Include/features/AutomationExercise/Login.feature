Feature: Login Automation Exercise

  Background: Users login page
    Given Users navigates to home page
    And Click on 'Signup / Login' button
    
	@TC01_Login_001_TC001 @Positive
  Scenario Outline: Test login Successful
    When Enters an email <email> and password <password>
    And Click on 'login' button
    Then Users is navigated to home page with account
    And Click on 'Logout' button then users back to login page

  	Examples: valid credentials
      | email		 									| password   		|
      | learncloud1509@gmail.com 	| Master@12345 	|
      
  @TC01_Login_001_TC002	@Negative
  Scenario Outline: Test Failed login using wrong credentials
  	When Enters an email <email> and password <password>
  	And Click on 'login' button
  	Then Users should NOT be able to login successfully
  	
  	Examples: invalid email and password
  		| email 										| password			|
  		| learncloud1509@gmail.com	| Master@okokoko |
  		
  @TC01_Login_001_TC003	@Negative
  Scenario Outline: Test Failed login using wrong credentials
  	When Enters an email <email> and password <password>
  	And Click on 'login' button
  	Then Users should NOT be able to login successfully
  	
  	Examples: invalid email and password
  		| email 										| password			|
  		| juando@gmail.com					|	Master@12345	|
