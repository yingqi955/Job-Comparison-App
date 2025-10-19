# Test Plan 

Author: Janak Regmi, Team 22
Date: 10/11/2025



## 1 Testing Strategy



### 1.1 Overall Strategy

We will use a combination of unit testing, integration testing, instrumentation (UI) testing, and manual system testing:



- **Unit tests**: test business logic and calculation functions (JUnit, Robolectric where appropriate).  

- **Integration tests**: test interaction between storage (SQLite or DAO) and model classes (JUnit + instrumentation as needed).  

- **UI tests**: test user flows and UI behavior on emulator/device (Android Espresso).  

- **System tests/manual tests**: end-to-end scenario checks (install APK on a clean AVD/device and walk through features).  

- **Regression testing**: re-run core automated tests before any milestone release (D3, D4) and after bug fixes.



**Who performs which testing activities**

- Unit tests: Developer of that function.

- Integration tests: Developer of persistence layer/DB layer and tester.

- Instrumentation/UI tests: Developer implementing screens + one peer reviewer(tester).

- System / manual tests \& APK install verification: Test coordinator (rotates weekly).



### 1.2 Test Selection

We will use a mix of:

- **White-box for unit tests** (target critical functions: scoring algorithm, input validators).  

- **Black-box for UI and manual tests** (form validation, missing fields, negative values).  

- **E2E tests** (add job, edit, compare, persist).



### 1.3 Adequacy Criterion

### Black Box Testing
- Unit tests should cover **at least 70% coverage of core logic.**

- All critical user flows (add/edit/delete/compare/persist) must pass in system testing. 

- No high-severity bugs allowed; Medium/low bugs must have issues created and owners assigned.





### 1.4 Bug Tracking

- Use **GitHub Issues** in the team repository to log bugs and enhancements.  

- Bug report template (minimum):

&nbsp; - Title: `BUG - <short summary>`  

&nbsp; - Body: Steps to reproduce, expected result, actual result, device/emulator used, app version / commit ID, screenshots/logcat if available.  

- Bug severity levels: **High** (crash, data loss), **Medium** (incorrect calculation), **Low** (minor UI). Assign owner and milestone (D3/D4).



### 1.5 Technology

- **Unit tests**: AVD Pixel API 34 

- **Manual**: AVD Pixel API 34 and at least one physical device (Android 14) for final verification.  



# 2 Test Cases



| ID    | Name                          | Purpose                                   | Steps                                                                                                     | Expected Result                                                                        | Actual Result | Pass/Fail | Notes/Screenshot |
|-------|-------------------------------|-------------------------------------------|-----------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------|---------------|-----------|------------------|
| TC-01 | App Launch                    | Verify app starts and main screen appears | 1. Install APK or run on emulator.<br>2. Launch app.               | App opens without crash, displays main list or "No jobs yet" screen.         | App launched without any issues | Pass | ![TC-01](screenshots/TC-01_AppLaunch.png) |
| TC-02 | Add Current Job               | Verify adding or editing current job works           | 1. Main → “Enter/Edit Current Job”.<br>2. Fill required fields.<br>3. Tap Save.<br>4. Return to the menu and reopen the screen. | Current job information is saved and shows upon selecting 'enter or edit current job'. | User is able to add Current job and return to main menu after save/update. As well user can see the entered information when they go to the "enter current job" again. | Pass  | ![TC-02](screenshots/TC-02_CurrentJob.png) |
| TC-03 | Create Job Offer (valid input)      | Verify job creation flow                  | 1. Go to Main → “Add Job Offer”.<br>2. Fill all required fields (Title, Company, Salary, Location, etc.).<br>3. Tap Save. | Job saved and visible in the job list with correct values.                                 | User is able to add or create the job with valid data | Pass | ![TC-03](screenshots/TC-03_CreateOffer_Valid.png) |
| TC-04 | Create Job Offer (invalid input) | Verify form validation for empty/invalid fields         | 1. Open “Add Job Offer”.<br>2. Leave a required field empty or enter a negative salary.<br>3. Tap Save. | Validation message shown, save blocked. Field-level errors displayed.                  | User is not able to add or create a job with invalid data or an empty field gets the error message while pressing the “Add Job Offer” button.  | Pass | ![TC-04_A](screenshots/TC-04_CreateOffer_Invalid_A.png), ![TC-04_B](screenshots/TC-04_CreateOffer_Invalid.png) |
| TC-05 | Edit Current Job             | Verify edits persisted                      | 1. Select the existing Job.<br>2. Modify salary or benefits.<br>3. Save.<br>4. Reopen job details. | Current job saved, persists correctly, and fields reload with saved data. | User is able to update Current Job with new data value | Pass | ![TC-05_A](screenshots/TC-05_CurrentJob_AfterChange.png), ![TC-05_B](screenshots/TC-05_CurrentJob_BeforeChange.png) |
| TC-06 | Persistence between runs      | Verify data persistence between app restarts            | 1. Create job(s).<br>2. Force close the app or reboot the emulator.<br>3. Reopen app. | Previously created jobs still appear; no data loss. | It was the same data and information after closing and going back to the app or restarting the app | Pass | ![TC-06](screenshots/TC-06_Persistence.png) |
| TC-07 | Compare two offers            | Verify comparison screen works correctly          | 1. Create at least two jobs (Current job and Job offer or Job offer and job offer).<br>2. Select both and click Compare. | Comparison view opens with side-by-side metrics and a recommended choice or score. | User is able to compare and values are displayed side by side. | Pass | ![TC-07](screenshots/TC-07_CompareTwoOffers.png) |
| TC-08 | Calculation accuracy          | Verify scoring function correctness         | 1. Input known job values (see Test Data).<br>2. Run compare.<br>3. Manually calculate adjusted scores. | App computes score matching manual calculation. | The manual calculation matches the app’s Job Scores shown in the screenshot. | Pass | ![TC-08](screenshots/TC-08_CalculationAccuracy.png)  |
| TC-9 | Adjust Comparison Weights     | Verify weight adjustment and persistence        | 1. Go to Main → “Comparison Settings”.<br>2. Set weights (0–9) for each attribute.<br>3. Tap Save.<br>4. Reopen settings. | Entered weights persist correctly and affect job ranking in comparisons. | Verified that adjusted comparison weights values are displayed when we reopen a tab. | Pass | ![TC-9_A](screenshots/TC-09_AdjComWeig_AfterChange.png), ![TC-9_A](screenshots/TC-09_AdjComWeig_BeforeChange.png) |
| TC-10 | UI Responsiveness (Rotation) | Verify UI adapts across orientation changes | 1. Launch app. 2. Open Job List or Compare screen. 3. Rotate device from portrait → landscape → portrait. | UI adjusts correctly without overlap or cutoff. No crash. Data remains visible after rotation. | Working as Expected when we rotate device from portrait - landscape - portrait | Pass | ![TC-10 Landscape](screenshots/TC-10_Rotation_Landscape.png), ![TC-10 Portrait](screenshots/TC-10_Rotation_Portrait.png)|
| TC-11 | UI Responsiveness (Screen Sizes) | Verify UI adapts across different emulator/device screen sizes | 1. Run the app on Pixel 6 (phone). 2. Run app on Pixel tablet. 3. Navigate to Job List and Compare screens. | UI layouts adjust proportionally (no cut-off, scaling issues, or misalignment). | verified that UI layouts adjust proportionally (no cut-off, scaling issues, or misalignment). | Pass | ![TC-11_Tablet](screenshots/TC-11_UI_Response_PixcelTablet.webp), ![TC-11_Tablet_A](screenshots/TC-11_UI_Response_PixcelTablet_A.webp), ![TC-11](screenshots/TC-11_UI_Response_Pixcel_6.png)|
| TC-012 | Empty state                   | Verify proper handling when no data exists | 1. Fresh install / cleared app data.<br>2. Open app. | Shows "No job offers yet" message and Add button. No crash. | System works as expected | Pass | ![TC-12](screenshots/TC-12_EmptyState.png) |
| TC-13 | Navigation & New Comparison | Verify "Go Back to Main Menu" and "New Comparison" buttons work correctly | 1. Launch app on Pixel 6. 2. Navigate to Job Comparison Results screen. 3. Tap **Go Back to Main Menu** → confirm return to main menu with no crash. 4. Navigate back to Job Comparison Results. 5. Tap **New Comparison** → confirm that the comparison form resets and allows selecting jobs again. | App returns to main menu correctly. New Comparison clears the previous selection and loads a fresh comparison screen. | System work as expected | Pass | ![TC-13](screenshots/TC-13_Navigation_NewComparison.png) |


> Notes:


> - Filled with \*\*Actual Result\*\* and \*\*Pass/Fail\*\* for executed tests.

> - Will fill \*\*Actual Result\*\* and \*\*Pass/Fail\*\* after running tests for the rest.

> - If a test is not applicable to feature set, mark "N/A" and justify in Notes.



## 2.1 Test Data (sample)
Job A used for 'Current Job' and Job B for 'Job Offer':



**Job A**:

- Title: `Software Engineer II`  
- Company: `Aerospace, Inc.`
- Location: `Houston, TX`  
- Cost of Living Index: `145`  
- Yearly Salary: `95,000`
- Yearly Bonus: `10,000`  
- 401k match: `5.0`
- Internet Stipend: `100`
- Accident Insurance: `10,000`
- Tuition Reimbursement: `0`



**Job B**:

- Title: `Primary Software Engineer`
- Company: `George Housing`
- Location: `SLC, UT`
- Cost of Living Index: `89`
- Yearly Salary: `104,000` 
- Yearly Bonus: `0`
- 401k match: `3.0` 
- Internet Stipend: `300` 
- Accident Insurance: `20,000`
- Tuition Reimbursement: `1000`

  
### Expected Job Comparison

**Job 1 (Houston, COL 145):**  
- Adjusted Salary = 95,000 × 100 ÷ 145 = **65,517.24**  
- Adjusted Bonus = 10,000 × 100 ÷ 145 = **5,517.24**  
- Total (with benefits) ≈ **81,139.48**  
- Scaled = **13,694.83**   

**Job 2 (SLC, COL 89):**  
- Adjusted Salary = 104,000 × 100 ÷ 89 = **116,853.93**  
- Adjusted Bonus = 0  
- Total (with benefits) ≈ **138,156.93**  
- Scaled = **24,204.19**  


## 3 How to Run Tests and Progress

- Unit: `./gradlew test`  (100% done)

- UI: Run Manually APK on emulator/device and test all functionality. (100% done)



