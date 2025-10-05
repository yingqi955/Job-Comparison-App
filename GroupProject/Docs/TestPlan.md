Author: Janak Regmi, Team 22



# 1 Testing Strategy



## 1.1 Overall Strategy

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



## 1.2 Test Selection

We will use a mix of:

- **White-box for unit tests** (target critical functions: scoring algorithm, input validators).  

- **Black-box for UI and manual tests** (form validation, missing fields, negative values).  

- **E2E tests** (add job, edit, compare, persist).



## 1.3 Adequacy Criterion

### Black Box Testing
- Unit tests should cover **at least 70% coverage of core logic.**

- All critical user flows (add/edit/delete/compare/persist) must pass in system testing. 

- No high-severity bugs allowed; Medium/low bugs must have issues created and owners assigned.





## 1.4 Bug Tracking

- Use **GitHub Issues** in the team repository to log bugs and enhancements.  

- Bug report template (minimum):

&nbsp; - Title: `BUG - <short summary>`  

&nbsp; - Body: Steps to reproduce, expected result, actual result, device/emulator used, app version / commit ID, screenshots/logcat if available.  

- Bug severity levels: **High** (crash, data loss), **Medium** (incorrect calculation), **Low** (minor UI). Assign owner and milestone (D3/D4).



## 1.5 Technology

- **Unit tests**: AVD Pixel API 34 

- **Manual**: AVD Pixel API 34 and at least one physical device (Android 14) for final verification.  



# 2 Test Cases



| ID    | Name                          | Purpose                                   | Steps                                                                                                     | Expected Result                                                                        | Actual Result | Pass/Fail | Notes |
|-------|-------------------------------|-------------------------------------------|-----------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------|---------------|----------|-------|
| TC-01 | App Launch                    | Ensure app starts and main screen appears | 1. Install APK or run on emulator. 2. Launch app.                                                         | App opens without crash, displays main list or "No jobs yet" screen within 3s.         |  |  |  |
| TC-02 | Create Job Offer - valid      | Verify job creation flow                  | 1. Main -> Add Job. 2. Fill required fields (Title, Company, Base Salary, Location). 3. Save.             | Job saved and visible in job list with correct values.                                 |  |  |  |
| TC-03 | Create Job Offer - validation | Form validation checks                    | 1. Add Job. 2. Leave required fields empty or enter negative salary. 3. Attempt Save.                     | Validation message shown; save blocked. Field-level errors displayed.                  |  |  |  |
| TC-04 | Edit Job Offer                | Ensure edits persist                      | 1. Select existing job. 2. Modify salary or benefits. 3. Save.                                            | Changes reflected in list and details view.                                            |  |  |  |
| TC-05 | Add Current Job               | Verify current job add functoin           | 1. Main- -> Add Current Job. 2. Fill required fields. 3. Save.                                            | Current job information is saved and shows upon selecting 'enter or edit current job'. |  |  |  |
| TC-06 | Persistence between runs      | Data persists across app kills            | 1. Create job(s). 2. Force close app or reboot emulator. 3. Reopen app.                                   | Previously created jobs still appear; no data loss.                                    |  |  |  |
| TC-07 | Compare two offers            | Compare logic UI and output               | 1. Create at least two jobs. 2. Select both and click Compare.                                            | Comparison view opens with side-by-side metrics and a recommended choice or score.     |  |  |  |
| TC-08 | Calculation accuracy          | Test scoring function correctness         | Use test data (see Test Data section) and compute expected scores manually; run compare.                  | App computes score matching manual calculation.                                        |  |  | Provide test values in Notes. |
| TC-09 | Empty state                   | Behavior with no jobs                     | 1. Fresh install / cleared DB. 2. Open app.                                                               | Shows "No job offers" message and Add button. No crash.                                |  |  |  |



> Notes:

> - Will fill \*\*Actual Result\*\* and \*\*Pass/Fail\*\* after running tests.

> - If a test is not applicable to feature set, mark "N/A" and justify in Notes.



## Test Data (sample)
Will use these concrete values:



- **Job A**:

- Title: `Software Engineer I`  
- Company: `Aerospace, Inc.`
- Location: `Houston, TX`  
- Cost of Living Index: `145`  
- Yearly Salary: `90,000`
- Yearly Bonus: `10,000`  
- 401k match: `5.0`
- Internet Stipend: `100`
- Accident Insurance: `10,000`
- Tuition Reimbursement: `0`



- **Job B**:

- Title: `Primary Software Engineer`
- Company: `George Housing`
- Location: `SLC, UT`
- Cost of Living Index: `89`
- Yearly Salary: `95,000`
- Yearly Bonus: `0`
- 401k match: `2.0`
- Internet Stipend: `400`
- Accident Insurance: `20,000`
- Tuition Reimbursement: `1000`




# 3 How to Run Tests (if automated)

- Unit: `./gradlew test`  

- UI: `./gradlew connectedAndroidTest`  

- Manual: Run APK on emulator/device.  



