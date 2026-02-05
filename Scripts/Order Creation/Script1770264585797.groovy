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

WebUI.navigateToUrl('https://interfacecrm--uat.sandbox.my.salesforce.com/?ec=302&startURL=%2Fvisualforce%2Fsession%3Furl%3Dhttps%253A%252F%252Finterfacecrm--uat.sandbox.lightning.force.com%252Flightning%252Fo%252FAccount%252Flist%253FfilterName%253D__Recent')

WebUI.setText(findTestObject('Object Repository/Page_Login  Salesforce/input_Username_username'), 'pt11user11@interface.com.uat')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login  Salesforce/input_Password_password'), '0+iFog66CqFDe5FCa6wD5w==')

WebUI.click(findTestObject('Object Repository/Page_Login  Salesforce/input_Password_Login'))

WebUI.click(findTestObject('Object Repository/Page_Recently Viewed  Accounts  Salesforce/span_Golvbolaget I Arlv Ab'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/lightning-primitive-icon'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Show more actions'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/span_Create Sales Order TWOI'))

WebUI.setText(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/input_Pricebook_input-1287'), 
    'EMEA 842-SWE SEK Price Book')

WebUI.setText(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/input_Job Name_input-1292'), 
    'Test Order')

WebUI.setText(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/input_PO Number_input-1296'), 
    '14256')

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Select an Option'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/span_Retail'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Select an Option_1'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/span_VT2 Online Trading'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Save Draft'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/span_Line Items'))

WebUI.setText(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/input_Search for Product (shows top 100 mat_b506b5'), 
    'Transformation;Steppe.1628013;50cm x 50cm-4m² Box Global 16 Tiles;CQuest™Bio')

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/span_TransformationSteppe.162801350cm x 50c_512768'))

WebUI.setText(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/input_Quantity_input-1475'), 
    '1')

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Add'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Save Draft'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Submit to ERP'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_OK'))

WebUI.click(findTestObject('Object Repository/Page_Golvbolaget I Arlv Ab  Account  Salesforce/button_Go to Order'))

WebUI.closeBrowser()

