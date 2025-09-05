package com.automation.test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class EmployeelistPage {
	  private final WaitUtils wait;
	  private final WebDriver driver;
	  
	    private final By searchInput = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
	    private final By searchButton = By.xpath("//button[@type='submit']");

	    public EmployeelistPage(WebDriver driver, WaitUtils wait) {
	        this.wait = wait;
	        this.driver=driver;
	    }

	    public void searchEmployee(String fullName) {
	        wait.visible(searchInput).sendKeys(fullName);
	        wait.clickable(searchButton).click();
	    }

	    public boolean isEmployeeInResults(String firstName, String lastName) {
	        // Wait for table to appear
	        By tableLocator = By.cssSelector(".oxd-table-body");
	        WebElement table = wait.visible(tableLocator); // wait until table loads

	        // Scroll table into view
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", table);

	        // check row contains both first and last name anywhere
	        By resultRow = By.xpath(
	            "//div[@class='oxd-table-card'][contains(.,'" + firstName + "') and contains(.,'" + lastName + "')]"
	        );

	        // Wait until the row is visible
	        return wait.visible(resultRow).isDisplayed();
	    }



 
	
}
