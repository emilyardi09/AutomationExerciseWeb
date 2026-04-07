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

class Login {
	@Given("Users navigates to home page")
	def Users_navigates_to_home_page() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl(GlobalVariable.urlautomationexercise)
		WebUI.takeScreenshot()
	}

	@And("Click on 'Signup / Login' button")
	def Click_on_Signup_Login_button() {
		WebUI.click(findTestObject('Menu/signup_login_menu'))
	}

	@When("Enters an email (.*) and password (.*)")
	def Enters_an_email_password(String email, String password) {
		WebUI.verifyElementText(findTestObject('Login/login_to_your_account_txt'), 'Login to your account')
		if (email != 'none') {
			WebUI.setText(findTestObject('Login/email_txt'), email)
		}
		
		if (password != 'none') {
			WebUI.setText(findTestObject('Login/password_txt'), password)
		}
		WebUI.takeScreenshot()

	}

	@And("Click on 'login' button")
	def Click_on_login_button() {
		WebUI.click(findTestObject('Login/login_btn'))
	}

	@Then("Users is navigated to home page with account")
	def Users_is_navigated_to_home_page_with_account() {
		WebUI.verifyElementVisible(findTestObject('Login/logout_btn'))
		WebUI.takeScreenshot()
	}
	

	@And("Click on 'Logout' button then users back to login page")
	def Click_on_Logout_button_then_users_back_to_login_page() {
		WebUI.click(findTestObject('Login/logout_btn'))
		WebUI.closeBrowser()
		
	}

	@Then("Users should NOT be able to login successfully")
	def Users_should_not_be_able_to_login_unsuccessfully() {
		WebUI.verifyElementVisible(findTestObject('Login/errorMessage_txt'))
		WebUI.delay(1)
		WebUI.takeScreenshot()
		WebUI.closeBrowser()
	}
}