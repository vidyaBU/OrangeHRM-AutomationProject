This project is a Selenium Test Automation Framework built with Java, TestNG, Maven, and Extent Reports to test workflows on the OrangeHRM Demo
 site.
It follows the Page Object Model (POM) design pattern for maintainability and reusability.

src/test/java/com/automation/test/
│
├── E2EPom.java            # End-to-End Test Case
├── LoginPage.java         # Page Object for Login
├── DashboardPage.java     # Page Object for Dashboard
├── PimPage.java           # Page Object for PIM (Add Employee)
├── EmployeelistPage.java  # Page Object for Employee List
├── WaitUtils.java         # Utility for Explicit Waits

Tech Stack
Java 11+
Selenium WebDriver
TestNG
Maven
Extent Reports
Page Object Model (POM)

The framework automates the following end-to-end workflow:

Launch browser and open OrangeHRM login page.
Login as Admin.
Navigate to PIM → Add Employee.
Add a new employee (e.g., David Miller).
Verify employee profile page is displayed.
Logout and re-login.
Navigate to PIM → Employee List.
Search for the newly added employee.
Assert that the employee record appears in the list.
Generate an Extent HTML report for test execution.

Reporting

Extent Report is generated automatically after test execution.
Report location: /reports/extent-report.html


Future Enhancements

Add Data-Driven Testing (Excel/CSV).
Integrate Jenkins for CI/CD.
Capture screenshots on failure.
Parallel test execution with TestNG.
