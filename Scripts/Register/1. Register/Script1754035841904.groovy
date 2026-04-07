import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.urlautomationexercise)

WebUI.click(findTestObject('Menu/signup_login_menu'))

WebUI.verifyElementText(findTestObject('Register/new_user_signup_txt'), 'New User Signup!')

WebUI.setText(findTestObject('Register/name_txt'), name)

WebUI.setText(findTestObject('Register/email_address_txt'), email)

WebUI.click(findTestObject('Register/signup_btn'))

WebUI.verifyElementPresent(findTestObject('Register/Enter Account Information/enter_account_information_txt'), 0)

WebUI.verifyElementText(findTestObject('Register/Enter Account Information/title_lbl'), 'Title')

if (sex == 'Mr') {
	WebUI.click(findTestObject('Register/Enter Account Information/mr_rbt'))
} else {
	WebUI.click(findTestObject('Register/Enter Account Information/mrs_rbt'))
}


WebUI.setText(findTestObject('Register/Enter Account Information/password_txt'), password)

WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/day_select'), day, true)

WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/month_select'), month, true)

WebUI.selectOptionByValue(findTestObject('Register/Enter Account Information/year_select'), year, true)

if (signUp == 'C') {
	WebUI.click(findTestObject('Register/Enter Account Information/signUp_chk'))
} else {
	WebUI.uncheck(findTestObject('Register/Enter Account Information/signUp_chk'))
	
}

if (receive == 'C') {
	WebUI.click(findTestObject('Register/Enter Account Information/receive_chk'))
} else {
	WebUI.uncheck(findTestObject('Register/Enter Account Information/receive_chk'))
}


WebUI.setText(findTestObject('Register/Address Information/first_name_txt'), firstName)

WebUI.setText(findTestObject('Register/Address Information/last_name_txt'), lastName)

WebUI.setText(findTestObject('Register/Address Information/company_txt'), company)

WebUI.setText(findTestObject('Register/Address Information/address1_txt'), address1)

WebUI.setText(findTestObject('Register/Address Information/address2_txt'), address2)

WebUI.selectOptionByValue(findTestObject('Register/Address Information/country_select'), country, true)

WebUI.setText(findTestObject('Register/Address Information/state_txt'), state)

WebUI.setText(findTestObject('Register/Address Information/city_txt'), city)

WebUI.setText(findTestObject('Register/Address Information/zipcode_txt'), zipcode)

WebUI.setText(findTestObject('Register/Address Information/mobile_number_txt'), mobileNumber)

WebUI.click(findTestObject('Register/Address Information/create_account_btn'))

WebUI.verifyElementPresent(findTestObject('Register/Address Information/account_created_txt'), 0)

WebUI.click(findTestObject('Register/Address Information/continue_btn'))

WebUI.verifyElementVisible(findTestObject('Login/logout_btn'))

WebUI.delay(2)

WebUI.closeBrowser()

