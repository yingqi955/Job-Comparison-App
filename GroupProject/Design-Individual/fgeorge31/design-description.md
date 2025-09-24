# Job Compare App Design Description

Author: Franklin Reji George (fgeorge31)

## Design Explanation for each Requirement

### Requirement 1
>When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).

The 4 main actions that the user can perform in the app are represented as operations in the `JobCompareUser` class in my design. This class will be the entry point and main orchestrator of my system. The main menu is not represented in my design as it will be included in the GUI implementation.

### Requirement 2
>When choosing to enter current job details, a user will:
>
>a. Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:
>
>i. Title
>
>ii. Company
>
>iii. Location (entered as city and state) iv. Cost of living in the location (expressed as an index)
>
>v. Yearly salary
>
>vi. Yearly bonus
>
>vii. 401K Match (0-6 inclusive, expressed as a whole percent)
>
>viii. Internet Stipend ($0-$360 Inclusive annually)
>
>ix. Accident Insurance ($0 to $50,000 inclusive annually)
>
>x. Tuition Reimbursement ($0 to $12000 inclusive annually)
>
>b. Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

In my design I have created the `Job` class to represent a unique job in the system and a specialization class (sub-class) named `CurrentJob` to hold current job's details. The `JobCompareUser` class's `updateCurrentJob()` operation will save or update the `currentJob` attribute when the user enters the current job details. The `JobCompareUser` can save at most 1 instance of `CurrentJob`. The cancellation and return to main menu will be realized as part of GUI implementation.

### Requirement 3
>When choosing to enter job offers, a user will:
>
>a. Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
>
>b. Be able to either save the job offer details or cancel.
>
>c. Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

Again this is realized using another specialization class (sub-class) of `Job` class called `JobOffer` class. The `JobCompareUser` class can add multiple job offers which will be stored as a list of `JobOffer` instances in the `jobOffers` attribute using the `addJobOffer()` operation. The `compareTwoJobs()` operation will allow user to compare the recently saved job offer with the current job offer if it exists. The comparison operation will use the `JobRanker` class to calculate the job score and to create their equivalent `RankedJob` class instance that will be used for comparison between both jobs. The cancellation and return to main menu will be realized as part of GUI implementation.

### Requirement 4
>When adjusting the comparison settings, the user can assign integer weights to:
>
>a. Yearly salary
>
>b. Yearly bonus
>
>c. 401K Match
>
>d. Internet Stipend
>
>e. Accident Insurance
>
>f. Tuition Reimbursement
>
>NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1
>
>- If no weights are assigned, all factors are considered equal.
>
>- The user must be able to either save the comparison settings or cancel both will return the user to the main menu.

For adjusting the comparison settings, the entered integer weights for each parameter are stored in a `ComparisonWeights` class's instance. The constraints and default values of each attribute is set appropriately. As the default values are set to 1, then when no weights are assigned, all parameters will have weight 1.
The `JobCompareUser` class's `updateComparisonWeights()` operation will update the `currentComparisonWeights` attribute. The cancellation and return to main menu will be realized as part of GUI implementation.

### Requirement 5
>When choosing to compare job offers, a user will:
>
>a. Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
>
>b. Select two jobs to compare and trigger the comparison.
>
>c. Be shown a table comparing the two jobs, displaying, for each job:
>
>i. Title
>
>ii. Company
>
>iii. Location
>
>iv. Yearly salary adjusted for cost of living
>
>v. Yearly bonus adjusted for cost of living
>
>vi. 401K Match (401K)
>
>vii. Internet Stipend (IS)
>
>viii. Accident Insurance (AI)
>
>ix. Tuition Reimbursement (TR)
>
>x. Job Score - (JS) Calculation shown in Requirement #6
>
>d. Be offered to perform another comparison or go back to the main menu.

The `getRankedJobSortedList()` operation in `JobCompareUser` class uses the `JobRanker` class to calculate the Job Score of each `Job` in system inclusive of all saved job offers and the current job and returns a sorted list of `RankedJob` instances with the adjusted yearly salary and bonus along with the Job Score. This list will be displayed when user selects compare option but the display action is not shown in my design as it will be realized as part of GUI implementation.  
  
When the user selects two jobs out of the list for comparison, the system will compare its `RankedJob` class instances using `compareTwoJobs()` operation. The ability to perform another comparison can be achieved using calling the same operations again. The return to main menu action will be handled in GUI implementation design.

### Requirement 6
>When ranking jobs, a job’s score is computed as the weighted average of:
>
>AYS + AYB + (AYS * 401K / 100) + IS + AI + TR
>
>where: AYS = Yearly Salary Adjusted for cost of living AYB = Yearly Bonus Adjusted for cost of living 401K = 401K Match (0-6 inclusive, expressed as a whole percent)
>
>IS = Internet Stipend ($0-$360 Inclusive annually)
>
>AI = Accident Insurance ($0 to $50,000 inclusive annually)
>
>TR = Tuition Reimbursement ($0 to $12000 inclusive annually)
>
>For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for 401K Match, and 1 for all other factors, the score would be computed as:
>
>JS = 2/9 * AYS + 2/9 * AYB + 2/9 * (AYS * 401K / 100) + 1/9 * IS + 1/9 * AI + 1/9 * TR

I decided to separate the job score calculation functionality into another class as this will ensure future proofing the class structures if in the future we may have to tweak the formula.  
The `JobRanker` class's `getRankedJob()` operation will use the passed `Job` argument and `ComparisonWeights` argument to calculate the Job Score using the weighted average of each `Job` parameter and return a `RankedJob` instance. This is used as explained in the compare job offers operation above.

### Requirement 7
>The user interface must be intuitive and responsive.

This is not shown in my design, as it is going to be handled in the GUI implementation.

### Requirement 8
>For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).

The app is designed as a simple CRUD based system and the class diagram doesn't show any communication mechanisms with external systems.