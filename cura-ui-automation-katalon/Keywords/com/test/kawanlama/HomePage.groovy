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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class HomePage extends BaseHelpers {


	private TestObject menuBar 			= createTestObject("menuBar", "id", "menu-toggle")
	private TestObject btnLogin			= createTestObject("btnLogin", "xpath", "//*[@id='sidebar-wrapper']/ul/li[3]/a")
	private TestObject txfUsername		= createTestObject("txfUsername", "id", "txt-username")
	private TestObject txfPassword		= createTestObject("txfPassword", "id", "txt-password")
	private TestObject btnLoginSubmit	= createTestObject("btnLoginSubmit", "id", "btn-login")
	private TestObject lblErrorMessage	=  createTestObject("lblErrorMessage", "xpath", "//*[contains(text(),'Login failed')]")



	private void loginWithCredentials(String username, String password) {
		WebUI.click(menuBar)
		WebUI.click(btnLogin)
		WebUI.delay(0.5)
		WebUI.setText(txfUsername, username)
		WebUI.setText(txfPassword, password)
		WebUI.delay(0.5)
		WebUI.takeScreenshot()
		WebUI.click(btnLoginSubmit)
		
	}
	private void verifyLoginFailed() {
		WebUI.verifyElementVisible(lblErrorMessage,FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.takeScreenshot()
	}
	
	private void verifySuccessLogoutByUrl() {
		
			WebUI.waitForPageLoad(3)
			WebUI.takeScreenshot()
			String currentUrl = WebUI.getUrl()
			String expectedUrl = GlobalVariable.WEB_URL
		
			WebUI.verifyMatch(currentUrl,expectedUrl,true,FailureHandling.CONTINUE_ON_FAILURE)
		}
}
