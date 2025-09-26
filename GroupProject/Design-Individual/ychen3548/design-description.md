# design-description

1. When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).

   ```
   To reflect this requirement, I created a class called "main menu" with several operations listed to accomplish enter, edit current job details, entering job offers, adjusting the comparison setting, and comparing job offers. While "disabled if no job offers were entered yet" is not reflected in the class diagram since this will be the logic to handle while actual implemented inside the function.
   
   In order to correctly reflect either enter or edit current job details, I created an attribute called "CurrentState" to reflect which state the user is performing, and later on to handle OR requirement inside enterCurrentJobPage() and editCurrentJobDetails().
   ```

2. When choosing to enter current job details, a user will:

   a. Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:

   i. Title

   ii. Company

   iii. Location (entered as city and state) iv. Cost of living in the location (expressed as an index)

   v. Yearly salary

   vi. Yearly bonus

   vii. 401K Match (0-6 inclusive, expressed as a whole percent)

   viii. Internet Stipend ($0-$360 Inclusive annually)

   ix. Accident Insurance ($0 to $50,000 inclusive annually)

   x. Tuition Reimbursement ($0 to $12000 inclusive annually)

   

   b. Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

	```
	I created a class called "CurrentJobDetails" to reflect the current job details page. 
	
	"isFirstTime()" will handle the situation where whether shows the user interface to user or not based on return value. If it is not the first time, simply just edit the details with editDetails() function.
	
	All the attributeds listed as requirement had reflected inside the attributes frame.
	
	Additionally, since the 401K match is any range from [0,6], I created a function "+ valid401kMatchRange(401kMatch): boolean
	" to reflect whether it is reasonable number or not.
	
	To reflect the either save or cancel and exit, I created an attribute called "isSaved" and will handle inside the returnMainMenu to allow user to select either saved or perform cancel and exit, and then return to main menu
	
	```

3.When choosing to enter job offers, a user will:

   a. Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.

   b. Be able to either save the job offer details or cancel.

   c. Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

   ```
   To reflect the Job Offer functionalities for all the details of the offer, I realized maybe I should have a job interface and let all the current job and job offer use this interface since they all share the same job attributes. I added the attributes as the current job page's. 
   
   To either save the job offer or cancel, I have a method called "saveOfferDetail" where based on the isSaved attributes.
   
   To enter the offer, I have the function "enterOffer(index):void" to allow user enter offer by selecting different element as of index.
   
   Having a returnMainMenu() to return to main page.
   
   To compare the offer, i have "+ comparableOffer(isSaved, currentJob != null): void" to reflect the saved job offer with is presented  current job detail.
   ```
4. When adjusting the comparison settings, the user can assign integer weights to:

a. Yearly salary

b. Yearly bonus

c. 401K Match

d. Internet Stipend

e. Accident Insurance

f. Tuition Reimbursement

NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1

- If no weights are assigned, all factors are considered equal.

- The user must be able to either save the comparison settings or cancel both will return the user to the main menu.

```
I created a class with name ComparisonSetting to reflect we are in the comparison setting page, it consists of attributes listed from the requirement. To reflect the "factor should be integer based from 0 to 9", i created getter and setter method for each attributes, allowing user to set the integer, the boundary zero will be set inside setter with correct logic.
To save the comparison setting, i have "+ saveChange(): MainMenu" where it will save the change and return to main menu. "+ exitWithoutSave(): MainMenu" this will cancel the change and return to mainmenu, to cancel the change, i have a function called "+ saveInitialSetting(): void" allowing the data back to initial state even user made a change on the data.
```


5. When choosing to compare job offers, a user will:

a. Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.

b. Select two jobs to compare and trigger the comparison.

c. Be shown a table comparing the two jobs, displaying, for each job:

i. Title

ii. Company

iii. Location

iv. Yearly salary adjusted for cost of living

v. Yearly bonus adjusted for cost of living

vi. 401K Match (401K)

vii. Internet Stipend (IS)

viii. Accident Insurance (AI)

ix. Tuition Reimbursement (TR)

x. Job Score - (JS) Calculation shown in Requirement #6

d. Be offered to perform another comparison or go back to the main menu.

```
to be able to sort from best to worst, every logic will be handled inside the "sortJobOffer()" inside the JobOffer class. And we can handle the current Job inside the sortJobOffer method as well.

To reflect that we are currently in the comparison state, i added an attribute "isComparedMode" to determine user is allow to pick any 2 jobs for comparison and pass the comparableOffer() method. 

If the system pass the comparableOffer() method, it will guide to a page with a table shown 2 jobs comparison with corresponding attributes, this case a class named "ComparableTable is created".

to reflect requirement d, I have "+ goBack():MainMenu
+ performOtherComparison(job, job):void". Allow either goback to main menu, or perform other comparison with the job selected from user.
```

6. When ranking jobs, a job’s score is computed as the weighted average of:

AYS + AYB + (AYS * 401K / 100) + IS + AI + TR

where: AYS = Yearly Salary Adjusted for cost of living AYB = Yearly Bonus Adjusted for cost of living 401K = 401K Match (0-6 inclusive, expressed as a whole percent)

IS = Internet Stipend ($0-$360 Inclusive annually)

AI = Accident Insurance ($0 to $50,000 inclusive annually)

TR = Tuition Reimbursement ($0 to $12000 inclusive annually)




For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for 401K Match, and 1 for all other factors, the score would be computed as:

JS = 2/9 * AYS + 2/9 * AYB + 2/9 * (AYS * 401K / 100) + 1/9 * IS + 1/9 * AI + 1/9 * TR


```
This is already reflected inside the JobScore atrribute. It will not be consider to modify UML diagram.
```

7. The user interface must be intuitive and responsive.

```
This will not be inside the UML diagram, i will handle it with GUI implementation.
```

8. For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).

```
This could be done using class references when implement the job tracking system. Hence this requirement will not be reflected inside the UML diagram.
```