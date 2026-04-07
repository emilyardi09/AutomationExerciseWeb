package stepDefinition
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When



class Register {
	@When("Enters an name (.*) and email address (.*)")
	public void enters_an_name_and_email_address(String Name, String Email) {
		WebUI.verifyElementText(findTestObject('Register/new_user_signup_txt'), 'New User Signup!')
		WebUI.setText(findTestObject('Register/name_txt'), Name)
		WebUI.setText(findTestObject('Register/email_address_txt'), Email)
		WebUI.takeScreenshot()
	}
	
	@And("Click on 'Signup' button")
	public void click_on_button() {
		WebUI.click(findTestObject('Register/signup_btn'))
		WebUI.takeScreenshot()
		
	}
	
	@And("Choose title sex (.*) Mr. and Mrs.")
	public void choose_title_Mr_and_Mrs(String Sex) {
		WebUI.verifyElementPresent(findTestObject('Register/Enter Account Information/enter_account_information_txt'), 0)
		if (Sex == 'Mr') {
			WebUI.click(findTestObject('Register/Enter Account Information/mr_rbt'))
		} else {
			WebUI.click(findTestObject('Register/Enter Account Information/mrs_rbt'))
		}
		
	}
	
	
	@And("Input (.*) in field password")
	public void input_password_in_field_password(String Password) {
		WebUI.setText(findTestObject('Register/Enter Account Information/password_txt'), Password)
	}
	
	@And("Choose random Date of birth : Day (.*) Month (.*) Year (.*)")
	public void choose_random_Date_of_birth(String Day, String Month, String Year) {
		WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/day_select'), Day, true)
		WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/month_select'), Month, true)
		WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/year_select'), Year, true)
	}
	
	@And("Select checkbox : Sign up (.*) for our newslatter")
	public void select_checkbox_Sign_up_for_our_newslatter(String SignUp) {
		if (SignUp == 'C') {
			WebUI.click(findTestObject('Register/Enter Account Information/signUp_chk'))
		} else {
			WebUI.uncheck(findTestObject('Register/Enter Account Information/signUp_chk'))
			
		}
	}
	
	@And("Select checkbox : Receive (.*) special offers from our partners")
	public void select_checkbox_Receive_special_offers_from_our_partners(String Receive) {
		if (Receive == 'C') {
			WebUI.click(findTestObject('Register/Enter Account Information/receive_chk'))
		} else {
			WebUI.uncheck(findTestObject('Register/Enter Account Information/receive_chk'))
		}
	}
	
	@And("Input (.*) in field first name")
	public void input_firstname_in_field_first_name(String FirstName) {
		WebUI.setText(findTestObject('Register/Address Information/first_name_txt'), FirstName)
		
	}
	
	@And("Input (.*) in field last name")
	public void input_lastname_in_field_last_name(String LastName) {
		WebUI.setText(findTestObject('Register/Address Information/last_name_txt'), LastName)
	}
	
	@And("Input (.*) in field company")
	public void input_NameCompany_in_field_company(String Company) {
		WebUI.setText(findTestObject('Register/Address Information/company_txt'), Company)
		
	}
	
	@And("Input (.*) in field address")
	public void input_address_in_field_address(String Address) {
		WebUI.setText(findTestObject('Register/Address Information/address1_txt'), Address)
		
	}
	
	@And("Input (.*) in field address2")
	public void input_address2_in_field_address(String Address2) {
		WebUI.setText(findTestObject('Register/Address Information/address2_txt'), Address2)
		
	}
	
	@And("Choose random country (.*)")
	public void choose_random_country(String Country) {
		WebUI.selectOptionByValue(findTestObject('Register/Address Information/country_select'), Country, true)
	}
	
	@And("Input (.*) in field state")
	public void input_state_in_field_state(String State) {
		WebUI.setText(findTestObject('Register/Address Information/state_txt'), State)
	}
	
	@And("Input (.*) in field city")
	public void input_city_in_field_city(String City) {
		WebUI.setText(findTestObject('Register/Address Information/city_txt'), City)
	}
	
	@And("Input (.*) in field zip code")
	public void input_in_field_zip_code(String ZipCode) {
		WebUI.setText(findTestObject('Register/Address Information/zipcode_txt'), ZipCode)
	}
	
	@And("Input (.*) in field mobile number")
	public void input_in_field_mobile_number(String MobileNumber) {
		WebUI.setText(findTestObject('Register/Address Information/mobile_number_txt'), MobileNumber)
	}
	
	@And("Click 'Create Account' button")
	public void click_button() {
		WebUI.click(findTestObject('Register/Address Information/create_account_btn'))
		
	}
	
	@And("Users is navigated to page ACCOUNT CREATED and click 'Continue' button")
	public void users_is_navigated_to_page_ACCOUNT_CREATED_and_click_button() {
		WebUI.verifyElementPresent(findTestObject('Register/Address Information/account_created_txt'), 0)
		WebUI.click(findTestObject('Register/Address Information/continue_btn'))
	}
	
	@Then("Users cannot register using existing email address")
	def Users_cannot_register_using_existing_email_address() {
		WebUI.verifyElementText(findTestObject('Register/email_existing_txt'), 'Email Address already exist!')
		WebUI.takeScreenshot()
		WebUI.closeBrowser()
	}
	
}