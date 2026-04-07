Feature: Register
  Users want to Register in the application

  Background: User open login page
    Given Users navigates to home page
    And Click on 'Signup / Login' button

  @TC_REGISTER.001 @Positive
  Scenario Outline: Test register users completing all the fields
    When Enters an name <Name> and email address <Email>
    And Click on 'Signup' button
    And Choose title sex <Sex> Mr. and Mrs.
    #And Check name field cannot entry
    #And Check email field cannot entry
   	And Input <Password> in field password
    And Choose random Date of birth : Day <Day> Month <Month> Year <Year>
    And Select checkbox : Sign up <SignUp> for our newslatter
    And Select checkbox : Receive <Receive> special offers from our partners
    And Input <FirstName> in field first name
    And Input <LastName> in field last name
    And Input <Company> in field company
    And Input <Address> in field address
    And Input <Address2> in field address2
    And Choose random country <Country>
    And Input <State> in field state
    And Input <City> in field city
    And Input <Zipcode> in field zip code
    And Input <MobileNumber> in field mobile number
    And Click 'Create Account' button
    And Users is navigated to page ACCOUNT CREATED and click 'Continue' button
    Then Users is navigated to home page with account
    And Click on 'Logout' button then users back to login page

    Examples: ACCOUNT INFORMATION AND ADDRESS INFORMATION
      | Name          | Email                   | Sex | Password     | Day | Month | Year | SignUp | Receive | FirstName | LastName | Company     | Address        | Address2 | Country   | State      | City     | ZipCode | MobileNumber |
      | learncloud739 | learncloud739@gmail.com | Mr  | Master@12345 |  15 |     9 | 1988 | N      | C       | test1     | everload | NameCompany | 72 Queens Road | Bisquit  | Australia | Queensland | Brisbane |   14432 |   0868746777 |

  @TC_REGISTER.001 @Positive
  Scenario Outline: Test Register only input in mandatory fields
  	When Enters an name <Name> and email address <Email>
    And Click on 'Signup' button
   	And Input <Password> in field password
    And Input <FirstName> in field first name
    And Input <LastName> in field last name
    And Input <Address> in field address
    And Choose random country <Country>
    And Input <State> in field state
    And Input <City> in field city
    And Input <Zipcode> in field zip code
    And Input <MobileNumber> in field mobile number
    And Click 'Create Account' button
    And Users is navigated to page ACCOUNT CREATED and click 'Continue' button
    Then Users is navigated to home page with account
    And Click on 'Logout' button then users back to login page
    
    Examples: ACCOUNT INFORMATION AND ADDRESS INFORMATION
      | Name  				| Email               		| Password     | FirstName | LastName | Address 	| Country			|	State	| City  	| Zipcode | MobileNumber	|
      | kitprotect717 | kitprotect717@gmail.com | Master@12345 | kit			 | protect  | Al Qalam  |	New Zealand	| Mecca | Medina 	|	234345 	| 085280765765 	|
  
  @TC_REGISTER.002 @Negative
  Scenario Outline: Test Register an existing name or email
  	When Enters an name <Name> and email address <Email>
    And Click on 'Signup' button
   	Then Users cannot register using existing email address
   	
    
    Examples: ACCOUNT INFORMATION AND ADDRESS INFORMATION
      | Name  				| Email               		|
      | kitprotect719 | kitprotect719@gmail.com |
  
  
  
  
  