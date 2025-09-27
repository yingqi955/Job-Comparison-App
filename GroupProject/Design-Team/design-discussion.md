# Design 1- Shaylee:
![Shaylee's Design](../Design-Individual/space9/design.png)



### Pros:
- I can see there's a weighting class which is really considerable						
- I assume the line without arrow means "has" relationships, and it indicated correctly with the number						
- it's really nice to see you handle the comparisonSetting with functions such as "cancelWeiting()", "saveWeighting()"!!
- Class names, relationships and their purposes are clear

- I liked the idea of using a single Job class to represent both current job and job offers. Makes the diagram simpler.

- Also, I liked that you used draft methods to save intermediary data to show the requirement of entering partial data before saving and cancelling it too.
### Cons:
- I can see you have a job class, is it a class or interface? might need to indicate it on the uml											
- the comparisonSetting class is also using some of the attributes from the job, we might need to have those attributes inside the comparisonSetting listed out as public for user to arrange them
- I'm not sure what's the type of this UML diagram, I see you have an actor there, I think the actor is for the use case diagram only, may need to double check during meeting.
- Although I liked the idea of using draft methods for requirements completeness, I also think that it might be redundant as entering and cancellation of partially filled forms can be handled by the GUI implementation.
- The methods can show the return types too
# Design 2- Yingchi:
![Yingchi's Design](../Design-Individual/ychen3548/design.png)


### Pros:
- You included the return type- that was good to remind me
- I like how you added currentState to track where the user is in the app
- It's very easy to understand! 	
- I like that you have a CompareTable class
- The class diagram is understandable and clear.

### Cons:
- getter & setter line - can remove or explicitly list the getters and setters
- Could add the ranges for the attributes
- I wasn't sure why there is a validity check for 401k match but not the other attributes that have ranges- might be more an error handling thing?
- Shouldn't we have a multiplicity relationship for JobOffer to MainMenu?
- I get the feeling that all of the classes are designed based on the GUI of the app. E.g. The CurrentJobDetails class is used to represent the first page/option in the main menu.
- The requirement states: ""For instance, at this level of detail, you do not have to show any purely GUI-specific classes."""
- It is not clear that at a time there could be at most one currentJob and more than one Job offers.
- I think the 4 operations should be methods of the MainMenu and not the other classes.
- Other classes should be designed for storing data alone and the operations can be offloaded to the MainMenu class which is the orchestrator of the app.
- We can pass instances of the other classes as arguments to the MainMenu methods."

# Design 3 - Franklin:
![Franklin's Design](../Design-Individual/fgeorge31/design.png)


### Pros:
- Very organized and well labeled			
- Your naming was very easy to understand 			
- I didn't think of doing 0..1 for number of current jobs, great			
- I really like how you structured RankedJob. It's very efficient.
- it contains Job class, JobComparison class, and even a ranker that I didn't think of
- I see you indicate the location as part of the utility with city and state indicated! Which is really cool
- I like how accurate you have the number listed on on the edge of the arrow to indicate the number relations
### Cons:
- Minor feedback but could change the attributes to constraints rather than ranges: 0<match401k<6, standard UML.
- Add Job 'has a' Location- maybe use as a regular class rather than a utility, since it represents data					
- JobRanker could be a utility class					
- It might be simpler to not have CurrentJob and Job. Since you still access Job from JobCompareUser
- For the middle part, the CurrentJob and JobOffer I am kind of confusing about the arrows indication and meaning
- The dash arrow means x "can" y. I see a lot of linkages, such as JobCompareUser "can" RankedJob?
- JobRanker and RankedJob is confusing for the name


# Design 4 - Janak: 
![Janak's Design](../Design-Individual/jregmi3/design.png)


### Pros:
- The class diagram is understandable and clearly represents the main requirements
- I like the design you used, it's different but really easy to parse visually
- You remembered to use return types- good reminder for me
- It was very clear to read 
### Cons:
- I think the ranges should be displayed in class diagrams as attribute constraints
- Include the constraints on the variables

# Team Design
![Team Design](design.png)
We decided to use Franklin's design as our template. We discussed changing the format where he had CurrentJob and JobOffer as classes inheriting from
the  `Job` class, but we ultimately decided to keep it, to provide for any changes in the way the CurrentJob and JobOffer are treated, as well as keeping 
the cardinality clear. We changed the JobRanker class to be stereotyped as a utility. We changed the name of JobCompareUser to JobCompareAppController, a more
wordy title, but that felt more descriptive of the purpose of the class. The User title was more general in case of more users down the road, but to stay in line
with the requirements for the assignment, we felt that naming was better. 
we changed the lines between the JobCompareAppController to be composition lines, as the controller is composed of 0-1 instances of
CurrentJob and 0-many instances of JobOffer. We did the same for ComparisonWeights. 
We updated RankedJob to have an aggregation relationship not just with Job, but with the controller. 


# Summary
We discussed the differences between types of diagrams thoroughly. Initially there was some disagreement about how to define a class diagram, but we settled it with
a good conversation. There was also a learning curve with which type of relationships existed between the classes. We also debated
the merits of the various utility classes we used. We discussed how to treat the JobRanker utility in context, and how inheritance worked there. We initially discussed
using a realization relationship, then decided against it. 