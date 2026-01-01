# Web Automation Test Framework

## 📌 Overview

This project is a **Web UI Automation Framework** built using **Katalon Studio** with a **scenario-based and data-driven** approach. The framework is designed to be **scalable, maintainable, and interview-ready**, following real-world SDET best practices.

The automation covers:

* Authentication (Login / Logout)
* Appointment booking
* Appointment history validation

---

## 🧰 Tech Stack

* **Katalon Studio**
* **Groovy**
* **Selenium WebDriver** (via Katalon)
* **Excel** for test data
* **Chrome Browser** (Incognito supported)

---

## 📁 Project Structure

```
Profiles/
Test Cases/
└── Test Case Detail/
├── Appointment/
│ ├── TC_CreateAppointment
│ ├── TC_CreateAppointment_without_MandatoryFields
│ └── TC_VerifyAppointment_inAppointmentHistory
└── Auth/


Test Scenario/
├── Appointment/
│ ├── TS_CreateAppointment_with_ValidData
│ ├── TS_CreateAppointment_without_MandatoryFields
│ └── TS_VerifyAppointment_inAppointmentHistory
└── Auth/


Test Suites/
├── Test Suites Create Appointment
└── Test Suites Login


Object Repository/
Data Files/
Checkpoints/


Keywords/
└── com.test.kawanlama/
├── AppointmentPage.groovy
├── BaseHelpers.groovy
└── HomePage.groovy


Test Listeners/
Reports/
Include/
Plugins/


build.gradle
console.properties
.gitignore

## 🧪 Test Data Management

* Test data is stored in **Excel**
* Data is retrieved using **Scenario ID**

Example:

```groovy
Map<String, Object> testData =
    BaseHelpers.getTestDataByScenarioId(
        'Login',
        '${GlobalVariable.TEST_DATA_LOCATION}/Web_Heroku_TestData.xlsx',
        'TS_Login_with_ValidCredentials'
    )
```

---

## 🔁 Scenario-Based Execution

Each scenario:

1. Opens browser (normal or incognito)
2. Executes business flow (login, appointment, etc.)
3. Performs verification
4. Closes browser

This approach ensures:

* Reusability
* Clear separation of concerns
* Easy maintenance

---



## ✅ Verification Strategy

Assertions are done using:

* **UI validation** (element visible / text equals)
* **Data persistence validation** (appointment history)

Example:

```groovy
WebUI.verifyEqual(actualProgram, expectedProgram)
```

---

## 🌐 Browser Configuration

* Chrome runs in **Incognito mode** via **Desired Capabilities**
* Popups and notifications are disabled for stability

Configuration is handled in:

```
Project Settings → Execution → Desired Capabilities → WebUI → Chrome
```

---

## 🧠 Best Practices Applied

* Scenario-based test execution
* Data-driven testing
* Reusable base scenarios
* Helper methods for common actions
* Clean and readable code structure

---

## 💬 Interview-Ready Statement

> "I designed the automation framework using a scenario-based and data-driven approach to improve reusability, readability, and long-term maintainability."

---
