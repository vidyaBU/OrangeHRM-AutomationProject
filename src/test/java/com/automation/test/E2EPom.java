package com.automation.test;
import com.automation.test.WaitUtils;
import com.automation.test.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;


public class E2EPom {

	  private WebDriver driver;
	    private WaitUtils wait;
	    private static ExtentReports extent;
	    private ExtentTest test;

	    @BeforeSuite
	    public void setupReport() {
	        new File("reports").mkdirs();
	        ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
	        extent = new ExtentReports();
	        extent.attachReporter(spark);
	    }

	    @BeforeMethod
	    public void setup() {
	        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver-win64\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        wait = new WaitUtils(driver);
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    }

	    @Test
	    
	    public void testAddEmployeeWorkflow() throws InterruptedException {
	    	
	    	test = extent.createTest("End-to-End: Add and Verify Employee");	
	        String firstName = "David";
	        String lastName = "Miller";
	        String fullName = firstName + " " + lastName;

	        // First Login
	        LoginPage login = new LoginPage(driver, wait);
	        login.login("Admin", "admin123");
	        
	        test.info("Logged in as Admin");

	        DashboardPage dashboard = new DashboardPage(driver, wait);
	        Assert.assertTrue(dashboard.isAtDashboard(), "Not on Dashboard after first login");
	        
	        test.pass("Navigated to Dashboard");

	        // Add Employee
	        dashboard.goToPIM();
	        PimPage pim = new PimPage(driver, wait);
	        pim.goToAddEmployee();
	        Thread.sleep(2000);
	        pim.addEmployee(firstName, lastName);
	        
	        test.pass("Added employee: " + fullName);
	        
	     

	     // assert profile page loaded (successful creation)
	     boolean profileLoaded = wait.visible(By.xpath("//h6[text()='Personal Details']")).isDisplayed();
	     Assert.assertTrue(profileLoaded, "Employee profile not displayed → Employee may not be created");
	     Thread.sleep(2000);
	        // Logout
	        dashboard.logout();
	        Assert.assertTrue(login.isAtLoginPage(), "Not redirected to Login Page after logout");
	        test.pass("Successfully logged out");

	        // Second Login new DashboardPage instance
	        login.login("Admin", "admin123");

	        DashboardPage dashboard2 = new DashboardPage(driver, wait);
	        dashboard2.goToDashboard();
	        Assert.assertTrue(dashboard2.isAtDashboard(), "Not on Dashboard after re-login");
	        test.pass("Re-logged in and navigated to Dashboard");
	        // Search Employee
	        dashboard2.goToPIM();
	        pim.goToEmployeeList();
	        EmployeelistPage listPage = new EmployeelistPage(driver, wait);
	        Thread.sleep(2000);
	        listPage.searchEmployee(fullName);
	        
	        Assert.assertTrue(listPage.isEmployeeInResults(firstName,lastName),
	                "Employee not found in Employee List!");
	        test.pass("Verified employee is present in Employee List: " + fullName);
	    }


	    @AfterMethod
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    @AfterSuite
	    public void flushReport() {
	        if (extent != null) {
	            extent.flush();
	        }
	    }	
	
}
