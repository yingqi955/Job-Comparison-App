**1.	When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet ).**

To realize this requirement, I set the Main Menu as the entry point. The main menu will have four buttons: Enter or 
Edit Current Job Details, Enter Job Offers, Adjust Comparison Settings, and Compare Job Offers. The first two will connect
to a class called JobController, which has methods to handle adding and editing a current job, adding a job offer,
and adding/saving/deleting a draft job (discussed more below.)

**2.	When choosing to enter current job details, a user will:
a.	Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:
i.	Title
ii.	Company
iii.	Location (entered as city and state)
iv.	Cost of living in the location (expressed as an index)
v.	Yearly salary 
vi.	Yearly bonus 
vii.	401K Match (0-6 inclusive, expressed as a whole percent)
viii.	Internet Stipend ($0-$360 Inclusive annually)
ix.	Accident Insurance ($0 to $50,000 inclusive annually)
x.	Tuition Reimbursement ($0 to $12000 inclusive annually)
b.	Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.**

To realize this requirement, when the "Enter or Edit Current Job Details" button is selected, it will connect to the 
JobController through the addDraftJob() method, which will bring up an interface that will display the Job class.
If a job already exists, a copy of currentJob 
will be opened, otherwise the fields will be empty. The job class has fields for each of the specified attributes (title, company,etc).
If the user chooses to save, saveDraftJob() will be used. If they cancel or exit without saving, deleteDraftJob() will
be called. saveDraftJob() will set the field currentJob with the information input by the user. 


**3. When choosing to enter job offers, a user will:
a.	Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
b.	Be able to either save the job offer details or cancel.
c.	Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with 
the current job details (if present).**


For this requirement, selection 'Enter Job Offer' will also connect to the an interface interacting with the JobController class. 
addDraftJob() will again be called, and the user will be able to enter the job information. Similarly to the last 
requirement, the methods to save/delete can be called based on if the user clicks 'save', 'cancel', or exits without saving. 
After selecting save, the user will be shown a dialog box with the buttons 'enter another offer' (this will start another
addDraftJob() cycle), return to the main menu, or compare the offer with the current job details. This last will only show up if
logic shows that currentJob exists, and after saving. If the user cancels, this dialog won't be shown. If a job is saved, it
will be added to the jobOfferList. 






**4.When adjusting the comparison settings, the user can assign integer weights to:
a.	Yearly salary
b.	Yearly bonus
c.	401K Match
d.	Internet Stipend
e.	Accident Insurance
f.	Tuition Reimbursement**
**NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1**
-	**If no weights are assigned, all factors are considered equal.**
-	**The user must be able to either save the comparison settings or cancel both will return the user to the main menu.**


When the user selects 'Adjust Comparison Settings' from the Main Menu, the class  ComparisonSetting will open an interface
to assign weights. ComparisonSetting has an attribute weighting, an instance of the Weighting class.
This class has built in weight attributes for salary, bonus, 401k matching, internet, accident insurance,
and tutition reimbursement. Each is an integer, has an initial value of 1 and is constrained to be from 0 to 9, inclusive. 
The user will
have the option to save the weights- this will update the weighting variable then return them to the main menu, or cancel, 
which will not update the value of weighting and return the user to the main menu. 





**5. When choosing to compare job offers, a user will:
a.	Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
b.	Select two jobs to compare and trigger the comparison.
c.	Be shown a table comparing the two jobs, displaying, for each job:
i.	Title
ii.	Company
iii.	Location 
iv.	Yearly salary adjusted for cost of living
v.	Yearly bonus adjusted for cost of living
vi.	401K Match (401K)
vii.	Internet Stipend (IS)
viii.	Accident Insurance (AI) 
ix.	Tuition Reimbursement (TR)
x.	Job Score - (JS) Calculation shown in Requirement #6
d.	Be offered to perform another comparison or go back to the main menu.**


When the user selects Compare Jobs from the main menu, the JobComparer class is called. This has a method rankJobs(),
which will perform the necessary computation to provide each job a score. rankJobs() takes jobOfferList (from JobController)
and userWeighting (from ComparisonSettings). 
rankJobs()  will use the weightings and the 
formula provided to calculate the job score for each job in the list, then show them listed highest-lowest, with the currentJob
at the top, highlighted in yellow. This list (rankedJobList) will
show up when Compare Jobs is clicked. There is also a method called compareJobs(job_1, job_2), where a user can select
the two jobs they want to compare. This method will display a table comparing the attributes for the two jobs. 









**6.	When ranking jobs, a job’s score is computed as the weighted average of:**

**AYS + AYB + (AYS * 401K / 100) + IS + AI + TR 
where:
AYS = Yearly Salary Adjusted for cost of living
AYB = Yearly Bonus Adjusted for cost of living
401K = 401K Match (0-6 inclusive, expressed as a whole percent) 
IS = Internet Stipend ($0-$360 Inclusive annually) 
AI = Accident Insurance ($0 to $50,000 inclusive annually) 
TR = Tuition Reimbursement ($0 to $12000 inclusive annually)**



**For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for 401K Match, and 1 for all other factors, the score would be computed as:
JS = 2/9 * AYS + 2/9 * AYB + 2/9 * (AYS * 401K / 100) + 1/9 * IS + 1/9 * AI + 1/9 * TR**


To satisfy this requirement, this calculation will be performed as described by the rankJobs() class. 


**7.	The user interface must be intuitive and responsive.**

This will be handled by the GUI

**8.	For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).**

There is nothing in my structure that invalidates this assumption. 