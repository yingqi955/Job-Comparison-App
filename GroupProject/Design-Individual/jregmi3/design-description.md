Assignment 5: Design Description

GT Username: jregmi3



This document shows how the UML design "Design.pdf" satisfies each requirement of the assignment. I copied each requirement and then described how my classes, attributes, and methods meet it. Also, listed the assumptions I made.



---



Requirement 1: Main menu and actions

\*\*Requirement:\*\* When the app starts, the main menu should appear. It lets the user (1) enter or edit current job, (2) enter job offers, (3) adjust comparison settings, or (4) compare job offers (disabled if no offers exist).



\*\*Design:\*\* The 'App' class has 'start()' and 'showMainMenu()' methods. It coordinates the menu. The 'App' talks to 'JobRepository' and 'JobComparator'. If the repository has no offers, the compare option is disabled.



---



\### Requirement 2: Enter current job details

\*\*Requirement:\*\* User can enter or edit the current job with fields: title, company, location, cost of living index, salary, bonus, 401K match (0–6), internet stipend (0 to 360), accident insurance (0 to 50000), and tuition reimbursement (0 to 12000). After save/cancel, return to the main menu.



\*\*Design:\*\* The 'Job' class has all these attributes. 'JobRepository' stores one 'currentJob'. The method 'updateCurrentJob()' is used to save it. Validation rules (like ranges) are checked before saving. The 'App' handles the menu flow.



---



\### Requirement 3: Enter job offers

\*\*Requirement:\*\* User can enter job offers with the same fields as the current job. After saving, they can add another, return to the main menu, or compare (if the current job exists).



\*\*Design:\*\* Each offer is also a 'Job'. 'JobRepository' keeps a list called 'offers'. The method 'addOffer(job)' stores new offers. The 'App' menu decides what to do after saving.



---



\### Requirement 4: Adjust comparison settings

\*\*Requirement:\*\* User can set weights (0 to 9) for salary, bonus, 401k, internet, accident, and tuition. Defaults are 1. Save/cancel returns to the menu. If no weights are set, all are equal.



\*\*Design:\*\* The 'ComparisonSettings' class has six weight attributes with a default value of 1. The 'validate()' method enforces the 0 to 9 rule. The methods 'totalWeight()' helps check if the weights sum to zero. If the total is zero, 'JobComparator' treats all weights as equal.



---



\### Requirement 5: Compare job offers

\*\*Requirement:\*\* The app shows a ranked list of job offers and the current job. User picks two jobs and sees a table comparing them (title, company, location, adjusted salary, adjusted bonus, 401k, internet, accident, tuition, and Job Score).



\*\*Design:\*\*  'JobComparator.rankJobs()' sorts jobs by Job Score. The 'App' displays the ranked list. 'JobComparator.compare()' creates a 'ComparisonResult'. That result holds both jobs, their scores, and has a 'toTable()' method to format the comparison table.



---



\### Requirement 6: Job Score formula

\*\*Requirement:\*\* JS is the weighted average of: adjusted salary + adjusted bonus + (adjusted salary \* 401k%) + internet stipend + accident insurance + tuition reimbursement.



\*\*Design:\*\* The 'Job' class has 'adjustedSalary()' and 'adjustedBonus()' methods. These adjust salary and bonus using the cost of living. 'computeScore(settings)' calculates the final JS. The formula is applied inside 'JobComparator'.  



\*\*Assumptions:\*\*  

\- Cost of living index uses 100 as baseline. Example: if index = 120, adjusted salary = salary \* (100/120).  

\- If total weights = 0, all weights are treated as equal (each weight = 1).  



---



\### Requirement 7: UI should be intuitive

\*\*Requirement:\*\* The UI should be clear and easy to use.



\*\*Design:\*\* This is mostly about implementation. In my design, the 'App' class organizes the flow. Specific buttons/menus are not shown in UML, but the flow matches the requirement.



---



\### Requirement 8: Single system only

\*\*Requirement:\*\* The system runs on one machine. No need to share across devices.



\*\*Design:\*\* The 'JobRepository' is an in-memory store. There is no persistence or networking in the design. It fits the single system assumption.



---



\### Requirement 9: Entry point class

\*\*Requirement:\*\* The design must show the entry point that ties the system together.



\*\*Design:\*\* The `App` class is the entry point. It starts the program and connects to the repository, comparator, and settings.



---



\### Requirement 10: Validation

\*\*Requirement:\*\* All inputs must be validated for ranges.



\*\*Design:\*\* 'ComparisonSettings.validate()' checks the weights (0 to 9). 'JobRepository' methods check fields of 'Job' (401k, internet, accident, tuition). This ensures invalid data is not saved.



---



\## Conclusion

My UML design has six main classes: 'App', 'Job', 'JobRepository', 'ComparisonSettings', 'JobComparator', and 'ComparisonResult'. Each requirement is covered. The Job Score calculation and validation rules are included. Assumptions about the cost of living and zero weights are explained. This shows the design is complete and ready for implementation.





