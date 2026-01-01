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
import com.test.kawanlama.AppointmentPage

import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

AppointmentPage appointment = new AppointmentPage()

'Step 1: Select Facility'
appointment.selectFacility(Facility)

'Step 2: Hospital Readmission'
appointment.setHospitalReadmission(HospitalReadmission)

'Step 3: Select Healthcare Program'
appointment.selectHealthcareProgram(HealthcareProgram)

'Step 4: Set Visit Date'
appointment.setDate(VisitDate)

'Step 5: Enter Comment'
appointment.enterComment(Comment)

'Step 6: Click Book Appointment'
appointment.clickBookAppointment()

'Step 7: Verify Book Appointment Success'
appointment.verifyBookAppointmentSuccess()

'Step 8: Verify Appointment History'
appointment.verifyAppointmentInHistory(Facility, HealthcareProgram, VisitDate, Comment)