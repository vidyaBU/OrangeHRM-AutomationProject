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

public class OrangeHrm_Login {

    private static ExtentReports extent;
    private ExtentTest test;
    private WebDriver driver;
   
    protected WaitUtils wait;

    @BeforeSuite
    public void setupReport() {
        new File("reports").mkdirs(); // create reports directory with extent report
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
    
    @Test(priority = 1)
    public void LoginOrangeHRM() throws InterruptedException {

        test = extent.createTest("Orange HRM Login");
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

        // Verify Dashboard
        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isAtDashboard(),
                "User is not redirected to Dashboard after login");

        
        
        boolean isLoginSuccessful = driver.getPageSource().contains("Dashboard");
        Assert.assertTrue(isLoginSuccessful, "Login  failed!");
        test.pass("Login Success");
        test.pass("Successfully navigated to Dashboard");
        
        //Question 2//
        
        WebElement Adminbtn = wait.clickable(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span"));
        Adminbtn.click();
      
        Thread.sleep(2000);
        
        boolean isAdminSuccessful = driver.getPageSource().contains("System Users");
        Assert.assertTrue(isAdminSuccessful, "Admin  failed!");
        test.pass("Navigated to Admin Section Successfully");
       
        
        test.pass("System User Page is Displayed");
        Thread.sleep(2000);
        
        
        //Question 3//
        
        WebElement dropdown = wait.clickable(By.xpath("//p[@class='oxd-userdropdown-name']"));
        dropdown.click();
        Thread.sleep(2000);

    
        WebElement logout = wait.clickable(By.xpath("//a[text()='Logout']"));
        logout.click();
        Thread.sleep(2000);
        test.pass("User Logout Successfully");
        
        boolean isLogoutSuccessful = driver.getCurrentUrl().contains("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");;
        Assert.assertTrue(isLogoutSuccessful, "Logout  failed!");
        test.pass("Logout Successfully");
        Thread.sleep(2000);
        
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
