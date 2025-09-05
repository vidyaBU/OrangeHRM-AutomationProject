package com.automation.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
	private final WebDriver driver;
    private final WaitUtils wait;

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.xpath("//button[@type='submit']");
    private final By dashboardHeader = By.cssSelector("header .oxd-topbar-header-breadcrumb h6");

    public LoginPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String username, String password) {
        wait.visible(usernameInput).sendKeys(username);
        wait.visible(passwordInput).sendKeys(password);
        wait.clickable(loginButton).click();
       wait.visible(dashboardHeader).click();
    }

    public boolean isAtLoginPage() {
        return driver.getCurrentUrl().contains("/auth/login");
    }
}
