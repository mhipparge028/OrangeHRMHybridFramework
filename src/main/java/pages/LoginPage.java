package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.WaitUtility;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By txtUsername = By.xpath("//input[@name=\"username\"]");
    By txtPassword = By.xpath("//input[@name=\"password\"]");
    By btnLogin = By.xpath("//button[@type='submit']");
    By logo = By.xpath("//img[@alt='company-branding']");
    By forgotPassword = By.xpath("//p[text()=\"Forgot your password? \"]");
    
    WaitUtility wait = new WaitUtility(driver);

    // Method to get Page Title
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    // Method to get Current Url
    public String verifyLoginPageUrl() {
        return driver.getCurrentUrl();
    }
    
    // Verify Logo is displayed
    public boolean isLogoDisplayed() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
    	return driver.findElement(logo).isDisplayed();
    }
    
 // Verify Username Field is displayed
    public boolean isUsernameFieldDisplayed() {
        return driver.findElement(txtUsername).isDisplayed();
    }
    
 // Verify Password Field is displayed
    public boolean isPasswordFieldDisplayed() {
        return driver.findElement(txtPassword).isDisplayed();
    }
    
 // Verify Login Button is displayed
    public boolean isLoginButtonDisplayed() {
        return driver.findElement(btnLogin).isDisplayed();
    }
    
 // Verify Forgot Password Link is displayed
    public boolean isForgotPasswordLinkDisplayed() {
        return driver.findElement(forgotPassword).isDisplayed();
    }
    
    
 // Enter Username
    public void enterUsername(String username) {
        driver.findElement(txtUsername).sendKeys(username);
    }

    // Enter Password
    public void enterPassword(String password) {
        driver.findElement(txtPassword).sendKeys(password);
    }

    // Click Login Button
    public void clickLoginButton() {
        driver.findElement(btnLogin).click();
    }

    // Verify Dashboard
    By dashboard = By.xpath("//h6[text()='Dashboard']");

    public boolean isDashboardDisplayed() {
        return driver.findElement(dashboard).isDisplayed();
    }
    
    public void clickLogin() {

        driver.findElement(btnLogin).click();
    }
}