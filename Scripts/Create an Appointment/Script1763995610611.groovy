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

def success = 'Login Success'
def failed = 'Login Failed'

WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com/')

WebUI.click(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/a_Make Appointment'))

WebUI.setText(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/input_Username_txt-username'), 
    'John Doe')

var_username = WebUI.getAttribute(findTestObject('Login page/Page_CURA Healthcare Service/input_Username_txt-username'), 
    'value', FailureHandling.STOP_ON_FAILURE)

WebUI.verifyEqual(var_username, 'John Doe')

WebUI.setEncryptedText(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/input_Password_txt-password'), 
    'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

WebUI.click(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/button_Login'))

boolean isloginSuccess = WebUI.verifyTextPresent('Make Appointment', false)

if(isloginSuccess) {
	WebUI.comment(success)
	}else {
	WebUI.comment(failed)
	}
	
WebUI.verifyTextPresent('Make Appointment', false)

WebUI.click(findTestObject('Login page/Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'))

WebUI.setText(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'), 
    '24/11/2025')

WebUI.verifyElementAttributeValue(findTestObject('Login page/Page_CURA Healthcare Service/input_Visit Date (Required)_txt_visit_date'), 
    'value', '24/11/2025', 0)

WebUI.click(findTestObject('Login page/Page_CURA Healthcare Service/textarea_Comment_txt_comment'))

WebUI.setText(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/textarea_Comment_txt_comment'), 
    'test')

WebUI.verifyElementAttributeValue(findTestObject('Login page/Page_CURA Healthcare Service/textarea_Comment_txt_comment'), 
    'value', 'test', 0)

WebUI.click(findTestObject('Object Repository/Login page/Page_CURA Healthcare Service/Page_CURA Healthcare Service/button_Book Appointment'))

WebUI.verifyTextPresent('Appointment Confirmation', false)

WebUI.closeBrowser()

