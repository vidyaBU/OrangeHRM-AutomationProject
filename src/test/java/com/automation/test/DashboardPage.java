package com.automation.test;
import com.automation.test.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class DashboardPage {
	 private final WebDriver driver;
	    private final WaitUtils wait;

	    //resuable variables declaration
	    
	    private final By dashboardHeader = By.cssSelector("header .oxd-topbar-header-breadcrumb h6");
	    private final By pimMenu = By.xpath("//span[text()='PIM']");
	    private final By userMenu = By.cssSelector(".oxd-userdropdown-name");
	    private final By logoutLink = By.xpath("//a[text()='Logout']");
	    private final By dashboardMenu = By.xpath("//span[text()='Dashboard']");
	    

	    public DashboardPage(WebDriver driver, WaitUtils wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	    public String getHeaderText() {
	        return wait.visible(dashboardHeader).getText();
	    }

	    //  Method to check if we are on the Dashboard
	    public boolean isAtDashboard() {
	    	
	    	return wait.visible(dashboardHeader).isDisplayed();
	        //return getHeaderText().equalsIgnoreCase("Dashboard");
	    }

	    // Assertion helper
	    public void assertAtDashboard() {
	        if (!isAtDashboard()) {
	            throw new IllegalStateException("Not on Dashboard page! Current header: " + getHeaderText());
	        }
	    }
	    
	    public void goToPIM() {
	        wait.clickable(pimMenu).click();
	    }

	    public void logout() {
	    	
	        wait.clickable(userMenu).click();
	        wait.clickable(logoutLink).click();
	    } 
	    
	    public void goToDashboard() {
	        wait.clickable(dashboardMenu).click();
	        wait.visible(dashboardHeader); // wait until header updates
	    }
	    
}
