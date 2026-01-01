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
import com.test.kawanlama.BaseHelpers

import internal.GlobalVariable
import net.sf.jasperreports.engine.export.oasis.BaseHelper

import org.openqa.selenium.Keys as Keys

String ScenarioId = "TS_CreateAppointment_without_MandatoryFields"
Map dataRow = BaseHelpers.getTestDataByScenarioId("Appointment", GlobalVariable.TEST_DATA_LOCATION + "/" + "Web_Heroku_TestData.xlsx", ScenarioId)

BaseHelpers.openBrowser()
WebUI.callTestCase(findTestCase('Test Cases/Test Case Detail/Auth/TC_Login'), dataRow, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.callTestCase(findTestCase('Test Cases/Test Case Detail/Appointment/TC_CreateAppointment_without_MandatoryFields'), dataRow, FailureHandling.CONTINUE_ON_FAILURE)
WebUI.closeBrowser()