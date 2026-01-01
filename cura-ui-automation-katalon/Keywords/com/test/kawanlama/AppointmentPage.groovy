package com.test.kawanlama

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class AppointmentPage extends BaseHelpers {

	private TestObject lblAppointment 				= createTestObject("lblAppointment", "id", "appointment")
	private TestObject drpFacility					= createTestObject("drpFacility", "id", "combo_facility") 
	private TestObject chkReadmission 				= createTestObject("chkReadmission", "id", "chk_hospotal_readmission")
	private TestObject txfVisitDate					= createTestObject("txfVisitDate", "id", "txt_visit_date")
	private TestObject txfComment					= createTestObject("txfComment", "id", "txt_comment")
	private TestObject btnBookAppointment			= createTestObject("btnBookAppointment", "id", "btn-book-appointment")
	private TestObject btnLogout					= createTestObject("btnLogout", "text", "Logout")
	private TestObject sideBar						= createTestObject("sideBar", "id", "menu-toggle")
	private TestObject lblAppointmentConfirmation	= createTestObject("lblAppointmentConfirmation", "text", "Appointment Confirmation")
	private TestObject btnHistory					= createTestObject("btnHistory", "text", "History")
	private TestObject lblHistory					= createTestObject("lblHistory", "xpath", "//*[@id='history']/div/div[1]/div/h2") 
	private TestObject txtFacility					= createTestObject("txtFacility", "id", "facility")
	private TestObject txtHospitalReadmission		= createTestObject("txtHospitalReadmission", "id", "hospital_readmission") 
	private TestObject txtHealthcareProgram			= createTestObject("txtApplyFor", "id", "program") 
	private TestObject txtComment					= createTestObject("txtComment", "id", "comment") 
	private TestObject txtVisitDate					= createTestObject("txtVisitDate", "xpath", "//*[@id='history']/div/div[2]/div[1]/div/div[1]") 
	
	
	private void verifyLandingInAppoinmentPage() {
		WebUI.takeScreenshot()
		if(WebUI.verifyElementPresent(lblAppointment, 3)) {
			KeywordUtil.markPassed("Success Landing to appointment page.")
		} else {
			KeywordUtil.markFailed("Failed : Landing to appointment page.")
		}
	}

	private void selectFacility(String facility) {
		WebUI.selectOptionByValue(drpFacility, facility, false)
		WebUI.delay(0.5)
	}

	private void setHospitalReadmission(String hospitalReadmission) {
		boolean apply = hospitalReadmission.toBoolean()
		boolean isChecked = WebUI.verifyElementChecked(chkReadmission,	2, FailureHandling.OPTIONAL)

		if (apply && !isChecked) {
			WebUI.click(chkReadmission)
		} else if (!apply && isChecked) {
			WebUI.click(chkReadmission)
		}
	}

	private void selectHealthcareProgram(String program) {
		selectProgramHealthCare(program)
	}

	private void setDate(String date) {
		WebUI.setText(txfVisitDate, date)
	}
	private void enterComment(String comment) {
		WebUI.setText(txfComment, comment)
	}

	private void clickBookAppointment() {
		WebUI.takeScreenshot()
		WebUI.click(btnBookAppointment)
	}
	
	private void clickLogout() {
		WebUI.click(sideBar)
		WebUI.click(btnLogout)
	}
	
	private void verifyBookAppointmentSuccess() {
		WebUI.verifyElementVisible(lblAppointmentConfirmation,FailureHandling.STOP_ON_FAILURE)
	}
	private void verifyMandatoryFiels() {
		String message = WebUI.executeJavaScript(
			"return arguments[0].validationMessage;",
			Arrays.asList(WebUI.findWebElement(txfVisitDate, 10))
		)
		
		WebUI.verifyMatch(message, "Please fill out this field.", false)
	}
	private void clickHistory() {
		WebUI.click(sideBar)
		WebUI.click(btnHistory)
	}
	
	private void verifyAppointmentInHistory(String facility, String program, String visitDate, String hospitalReadmission) { 
		clickHistory()
		WebUI.verifyElementVisible(lblHistory, FailureHandling.STOP_ON_FAILURE)
		hospitalReadmission = hospitalReadmission == 'Y' ? 'Yes' : 'No'
		
		WebUI.verifyElementText(txtHealthcareProgram,program,FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementText(txtFacility,facility,FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementText(txtHospitalReadmission,hospitalReadmission,FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementText(txtVisitDate,visitDate,FailureHandling.CONTINUE_ON_FAILURE)
		
		
		
	}
	
}
