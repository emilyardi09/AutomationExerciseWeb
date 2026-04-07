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

WebUI.click(findTestObject('Menu/product_menu'))

WebUI.verifyElementText(findTestObject('Product/all_product_txt'), 'ALL PRODUCTS')

WebUI.setText(findTestObject('Product/search_product_txt'), 'Blue')

WebUI.takeScreenshot()

WebUI.click(findTestObject('Product/submit_search_btn'))

WebUI.verifyElementText(findTestObject('Product/searched_product_txt'), 'SEARCHED PRODUCTS')

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Product/search_product_txt'), 'Not product')

WebUI.click(findTestObject('Product/submit_search_btn'))

WebUI.takeScreenshot()

WebUI.closeBrowser()

