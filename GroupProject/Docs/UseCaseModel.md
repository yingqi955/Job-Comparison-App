# Use Case Model

**Author**: Yingqi Chen and Team 022

## 1 Use Case Diagram

![use case diagram](../Docs/images/use-case-diagram.png)

## 2 Use Case Descriptions

### launch and navigate to main menu

**Requirement:** User is able to launch the app and view the main menu with these options: Manage Current Job, Manage job Offers, Adjust Comparion settings, Compare jobs where disable "Compare Jobs" until there exists at least one job offer.

**Preconditions:** 

- App is installed and starts without any error.
- local storage is accessible to fetch jobs.

**Post-conditions:**

- User can see the main menu.
- "Compare Jobs" is enabled/disabled based on whether the stored offers is empty or not.

**Scenarios:**

![first user flow: User opens app → System loads persisted data → Main menu shows with correct enabled/disabled states.](../Docs/images/1st-user-flow.png)



---

### Enter/Edit current job

**Requirement:** User is able to enter/edit the current job details: Title, Company, City, State, COL index, Salary, Bonus, 401k%, internet stipend, Accident Insurance, Tuition Reimbursement, and be able to validate ranges, save the job or cancel.

**Precondition:** App is running, user is on "Current Job" screen. The validation rules are available (being called).

**Post-conditions:** 

- Save: A single 'CurrentJob' record exists/updates.
- Cancel: no change persisted.

**Scenarios:**

![enter or edit current job User opens screen → Enters/edits fields → Taps Save → System validates → Persists `CurrentJob` → Returns to menu.](../Docs/images/enter-edit-current-job.png)



---

### Create Job offer

**Requirement:** The user is able to add one or more job offers with the same fields as current job. Where each offer is validated and persists, allowing functionalities such as "add another", "compare" or return to menu.

**Precondition:** app is running, user is in the `Job offer` screen. The validation rules are available in the app controller.

**Post-conditions:** 

- Save: a new job offer is added to the offer list.
- Cancel: the offer list remains unchanged.

**Scenarios:**

![User enters offer → Save → System validates and appends to list → UI confirms → User chooses next action.](../Docs/images/create-job-offer.png)

---

### Adjust comparison setting by using weights

**Requirement:** The user is able to allow adjustment from integer 0 to 9 for job attributes such as `Salary`, `Bonus`, `401k`, `internet stipend`, `accident insurance`, `tuition reimbursement`.

**Precondition:** app is running, the user is on `Comparison Settings` screen.

**Post-conditions:**

Save: `ComparisonWeights` is set and can be used for future ranking.

Cancel: weights remain default status.

**Scenarios:**

![User sets weights → Save → System validates (0–9) → Persists → Confirms.](../Docs/images/adjust-comparison-setting.png)

---

### View ranked job list

**Requirement:** The user is able to see all the jobs ranked best to worst by the computed job score, with the current job marked in the list.

**Precondition:** at least one job exists and the weights available.

**Post-conditions:** The ranked list displayed to the user, and user is allow to select 2 jobs for comparison.

**Scenarios:**

![User opens “Compare Jobs” → System computes/updates scores → Displays ranked list with Title & Company.](../Docs/images/show-ranked-job.png)

---

### Compare two jobs

**Requirement:** The user is able to select 2 jobs to compare (exactly 2) and show with the table contains title, company, location. AYS(annual adjusted salary), AYB(annual bonus adjusted), 401k%, IS, AI, TR, and job score.

**Precondition:**

the ranked list is visible and accurate, at least 2 jobs are available to choose from, and the job score computation method is available.

**Post-conditions:**

Comparison table is displayed to the user. The user is able to choose "compare another" or return to main menu.

**Scenarios:**

![User picks two jobs → System loads their `RankedJob` data → Displays side-by-side table.](../Docs/images/compare-2-job.png)

---

### Compute Job Score (System-side)

**Requirement:** The system should be able to compute job score with weighted average over formula `AYS + AYB + (AYS * 401K / 100) + IS + AI + TR` and be able to adjust the salary and bonus with COL index.

**Precondition:** job data and ComparisonWeights are available with valid numeric ranges.

**Post-conditions:** The rankedJob is produced accurately.

**Scenarios:**

![System receives job + weights → Computes AYS/AYB using COL → Applies weighted average → Returns `RankedJob`.](../Docs/images/compute-job-score.png)

---

### Persists and retrieve data

**Requirement:** The system itself should be able to save or retrieve `CurrentJob`, `JobOffer`, and `ComparisonWeights` to local storage, and with accurate CurrentJob and zero or more offers.

**Precondition:** local storage is available, or any kind of framework to store and retrieve data.

**Post-conditions:** Data is durably stored and reloaded for the future app launch.

**Scenarios:**

![On Save → System serializes and writes to storage → Confirms success. On Launch → System reads storage → Rehydrates models.](../Docs/images/retrieve.png)

