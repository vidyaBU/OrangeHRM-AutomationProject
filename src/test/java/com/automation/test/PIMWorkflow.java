package com.automation.test;
import java.io.File;

import org.openqa.selenium.By;
import com.automation.test.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class PIMWorkflow {

	  private static ExtentReports extent;
	    private ExtentTest test;
	    private WebDriver driver;
	   
	    protected WaitUtils wait;

	    @BeforeSuite
	    public void setupReport() {
	        new File("reports").mkdirs(); // create reports dir
	        ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
	        extent = new ExtentReports();
	        extent.attachReporter(spark);
	    }

	    @BeforeMethod
	    public void setupBrowser() {
	        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver-win64\\chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        wait = new WaitUtils(driver);
	    }	
	    
	  //Question 4 //  
	    @Test(priority = 1)
	    public void PIMworkflow()throws InterruptedException {
	    	
	    	 test = extent.createTest("PIM Workflow");
	         driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	         test.info("Launched Login Page");	

	         // Wait and enter username
	         WebElement usernameInput = wait.visible(By.name("username"));
	         usernameInput.clear();
	         usernameInput.sendKeys("Admin");

	         // Wait and enter password
	         WebElement passwordInput = wait.visible(By.name("password"));
	         passwordInput.clear();
	         passwordInput.sendKeys("admin123");

	         // Wait and click login
	         WebElement loginBtn = wait.clickable(By.xpath("//button[@type='submit']"));
	         loginBtn.click();
	         
	         Thread.sleep(1000);
	    	
	         WebElement PIMbtn = wait.clickable(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a"));
	         PIMbtn.click();
	         Thread.sleep(1000);
	         test.pass("Navigated to PIM Menu");
	         WebElement Add_Empbtn = wait.clickable(By.xpath("//a[text()='Add Employee']"));
	         Add_Empbtn.click();
	         Thread.sleep(1000);
	         test.pass("Navigated to Add Employee section");
	         
	         
	      // Wait and enter Firstname
	         WebElement firstname = wait.visible(By.xpath("//input[@name='firstName']"));
	         firstname.clear();
	         firstname.sendKeys("John");
	         
	      // Wait and enter Lastname
	         WebElement lastname = wait.visible(By.xpath("//input[@name='lastName']"));
	         lastname.clear();
	         lastname.sendKeys("Smith");
	         
	         WebElement Savebtn = wait.clickable(By.xpath("//button[@type='submit']"));
	         Savebtn.click();
	         
	         test.pass("User Added Successfully");
	         
	         Thread.sleep(4000);
	         // Validate Page 
	         boolean iscreatedSuccessful = driver.getPageSource().contains("Personal Details");
	         Assert.assertTrue(iscreatedSuccessful, "Account creation failed!");
	         test.pass(" You Are in Employee Profile Page");
	         
	         
	    }
	// Question 5
	    
	    @Test(priority = 2)
	    public void Search ()throws InterruptedException{
	    	
	    	
	    	 test = extent.createTest("Orange HRM Search in Admin");
	    	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	         test.info("Launched Login Page");	

	         // Wait and enter username
	         WebElement usernameInput = wait.visible(By.name("username"));
	         usernameInput.clear();
	         usernameInput.sendKeys("Admin");

	         // Wait and enter password
	         WebElement passwordInput = wait.visible(By.name("password"));
	         passwordInput.clear();
	         passwordInput.sendKeys("admin123");

	         // Wait and click login
	         WebElement loginBtn = wait.clickable(By.xpath("//button[@type='submit']"));
	         loginBtn.click();
	         
	         Thread.sleep(1000);
	         WebElement Adminbtn = wait.clickable(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span"));
	         Adminbtn.click(); 
	         
	         Thread.sleep(1000);
	         
	         WebElement Search = wait.visible(By.xpath("//input[@class='oxd-input oxd-input--active']"));
	         Search.clear();
	         Search.sendKeys("Admin");   
	          test.pass("User Searching");
	          
	          Thread.sleep(1000);
	          WebElement Searchbtn = wait.clickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]"));
	          Searchbtn.click(); 
	          Thread.sleep(3000);
	          
	          WebElement resultRow = wait.visible(By.xpath("//div[@class='oxd-table-card']//div[text()='Admin']"));

	       // Assert employee is displayed in the search result
	       Assert.assertTrue(resultRow.isDisplayed(), "Employee record not found in search results!");
	          
	         /* 
	       // Validate Record  
		         boolean iscreatedSuccessful = driver.getPageSource().contains("(1) Record Found");
		         Assert.assertTrue(iscreatedSuccessful, "Search may have failed!");
		         
		         */
		         test.pass("Search account found successfully"); 
	         
	       
	    	
	    	
	    	
	    	
	    }
	    
	    @AfterMethod
	    public void closeBrowser() {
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