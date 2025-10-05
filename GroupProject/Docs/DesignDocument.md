# Design Document

**Author**: Franklin George (Team 022)

**Version**: 1

**Date**: 10/05/2025

## 1 Design Considerations

### 1.1 Assumptions

* The system is a single user, single device application. There is no cross-device synchronization required.
* The Cost of Living Index is given as an integer, so we assume that 100 is the reference point (baseline). The formula `adjusted_amount = amount * (100 / cOLIndex)` is used.
* If all weights are set to 0, then they default to equal weighting (all weights are 1)

### 1.2 Constraints

* The Android app is built using target API level 34 i.e. Android 14.
* UI must be intuitive and responsive
* Attribute contstraints:
    * 401k match: 0–6 (whole percent)
    * Internet stipend: 0–360 (USD annually)
    * Accident insurance: 0–50,000 (USD annually)
    * Tuition reimbursement: 0–12,000 (USD annually)
* The comparison functionality must be enabled only when there is one saved current job and at least one saved job offer.

### 1.3 System Environment

* Hardware: Android Device, both Physical (phone) and Virtual (AVD)
* Platform: Android 14+
* Execution: Android Runtime
* Persistence: SQLite Database (via Room)

## 2 Architectural Design

### 2.1 Component Diagram

![Component Diagram](./design_doc_images/component_diagram.png "Component Diagram")

The app comprises of the following components:

* The **UI Layer** manages the Android specific UI controllers. It is responsible for handling user interaction and displaying data on the screen.
* The **Presentation Layer** consists of ViewModel that exposes observable state and delegates work to the Repository in Domain layer. The UI binds to ViewModel using LiveData to observe changes and to take action such as content updates.
* The **Domain Layer** consists of the Repository that provides a single point of access to the data. This also contains the modules that implement the business logic and domain specific utilities.
* The **Data Layer** is responsible to handle the persistence of data even after the app is exited. This is achieved using a SQLite database and an abstraction library called Room.

### 2.2 Deployment Diagram

Deployment is minimal. All components run on a single Android device within the execution runtime of the app. The software build is packaged as an APK file and deployed (installed) on an Android device. So, there is no need for a detailed deployment diagram.

## 3 Low-Level Design

* The app follows the principle of separation of concerns by creating various components/layers to separately manage each component of the app, such UI, Domain, Data layers.
* The UI is implemented using single Activity and multiple Fragment architecture. The navigation between Fragments is achieved using [Navigation component](https://developer.android.com/guide/navigation).
* The app uses [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel) to hold UI related data and [LiveData](https://developer.android.com/topic/libraries/architecture/livedata) so that UI components(Views) can observe the data and be updated due to changes. This helps in designing apps to follow the [MVVM](https://en.wikipedia.org/wiki/Model%E2%80%93view%E2%80%93viewmodel) (Model-View-ViewModel) pattern.
* The persistence of data is achieved by SQLite database. The app uses an SQLite abstraction library called [Room](https://developer.android.com/training/data-storage/room) persistence library that makes it easier to define and manage the database and its entities. The Room library defines Entities for each relational table in the database and DAOs (Data Access Objects) to query the tables. It also uses a Repository that provides APIs to access the data in the underlying database.
* As UI controls are executed on the main thread of the running app's process, any database access or compute intensive task must be offloaded to worker threads to prevent frozen screen or ANR (Application Not Responding) errors. The app uses ExecutorService threadpool to achieve this.

### 3.1 Class Diagram

The domain layer component uses the following classes:

![Class Diagram](./design_doc_images/class_diagram.png)

The class diagrams of other components will be added in future revisions of the design document.

## 4 User Interface Design

The wireframe for the various Fragments and their navigation are shown in the following image:

![GUI Wireframe](./design_doc_images/graphical_mockup.png)

