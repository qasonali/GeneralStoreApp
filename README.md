General Store App | Appium Automation Framework
Mobile UI test automation project for the General Store Android application, built with Java, Appium, TestNG, and Maven using the Page Object Model (POM) design pattern.
Tech Stack
Java
Appium with UiAutomator2
TestNG
Maven
Android emulator or physical Android device
Page Object Model (POM)
Test Coverage
Login screen
Fill in user details and navigate to the product list
Verify successful login and Products screen title
Verify male and female radio buttons are mutually exclusive
Select a country from a scrollable list
Product list
Verify products are displayed
Add products to the cart
Scroll to find additional products
Handle dynamically loaded elements with explicit waits
Cart screen
Verify cart product count and product names
Validate that the total purchase amount equals the sum of item prices
Verify empty-cart feedback/toast
Verify Terms & Conditions popup opens and closes
Test the checkout/website navigation button
> Test coverage listed above describes the intended scenarios for this framework. Check the test classes for the scenarios currently implemented and passing.
Suggested Project Structure
```text
src/
├── main/java/
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── ProductPage.java
│   │   └── CartPage.java
│   └── utils/
│       └── WaitUtils.java
└── test/java/
    ├── BaseTest.java
    └── tests/
        ├── LoginPageTest.java
        ├── ProductTest.java
        └── CartTest.java
```
Package and class names may differ in the actual repository.
Prerequisites
Install a compatible JDK and Maven.
Install Node.js, Appium Server, and the UiAutomator2 driver.
Set up Android SDK tools and an emulator or connected Android device.
Make the General Store APK available to the test configuration.
Update device capabilities, APK path, and Appium server URL for your environment.
Running Tests
Start your emulator or connect your device.
Start the Appium server.
From the project root, run:
```bash
mvn clean test
```
If the repository uses a dedicated `testng.xml` suite, run it with the Maven Surefire configuration appropriate to the project, for example:
```bash
mvn clean test -Dsurefire.suiteXmlFiles=testng.xml
```
Framework Design
BaseTest: driver setup, teardown, and shared test prerequisites.
Page Objects: encapsulate screen locators and user actions.
WaitUtils: reusable explicit waits for visible, clickable, and list elements.
Test classes: contain TestNG test methods and assertions.
Notes
A RecyclerView may expose only currently rendered items. Re-locate elements after scrolling instead of assuming a fixed list index.
Verify browser launch behavior against the actual device configuration rather than assuming Chrome always opens.
License
No license has been specified. Add a `LICENSE` file if you intend to define reuse permissions.
