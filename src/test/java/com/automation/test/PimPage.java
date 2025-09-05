package com.automation.test;


import com.automation.test.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage {

	 private final WebDriver driver;
	    private final WaitUtils wait;

	    private final By addEmployeeMenu = By.linkText("Add Employee");
	    private final By employeeListMenu = By.linkText("Employee List");

	    private final By firstNameField = By.name("firstName");
	    private final By lastNameField = By.name("lastName");
	    private final By saveButton = By.xpath("//button[@type='submit']");
	    private final By dashboardHeader = By.cssSelector("header .oxd-topbar-header-breadcrumb h6");

	    public PimPage(WebDriver driver, WaitUtils wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

	    public void goToAddEmployee() {
	        wait.clickable(addEmployeeMenu).click();
	    }

	    public void goToEmployeeList() {
	        wait.clickable(employeeListMenu).click();
	    }

	    public void addEmployee(String firstName, String lastName) {
	        wait.visible(firstNameField).sendKeys(firstName);
	        wait.visible(lastNameField).sendKeys(lastName);
	        wait.clickable(saveButton).click();
	        wait.visible(By.xpath("//h6[text()='Personal Details']"));
	    }	
	
	
	
}
