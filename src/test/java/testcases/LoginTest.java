package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import dataprovider.ExcelDataProvider;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.LoggerUtility;

public class LoginTest extends BaseClass {

    @Test(priority = 1)
    public void verifyPageTitle() {

        LoginPage lp = new LoginPage(driver);

        String actualTitle = lp.getPageTitle();
        String expectedTitle = "OrangeHRM";

        Assert.assertEquals(actualTitle, expectedTitle, "Title is mismatched");
        System.out.println("Page Title Verified Successfully");
    }
    
    @Test(priority = 2)
    public void verifyLoginPageUrl() {
    	
    	/// Create LoginPage object
        LoginPage lp = new LoginPage(driver);

        // Actual URL
        String actualURL = lp.verifyLoginPageUrl();

        // Expected URL
        String expectedURL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

        // Verification
        Assert.assertEquals(actualURL, expectedURL, "Login Page URL is incorrect.");

        System.out.println("Login Page URL Verified Successfully");
    }
    
    @Test(priority = 3)
    public void verifyOrangeHRMLogo() {
    	
    	LoginPage lp = new LoginPage(driver);
    	
    	boolean actualResult = lp.isLogoDisplayed();
    	
    	Assert.assertTrue(actualResult, "OrangeHRM logo is not displayed");
    	
    	System.out.println("OrangeHRM logo verified successfully");
    }
    
    @Test(priority = 4)
    public void verifyUsernameField() {

        LoginPage lp = new LoginPage(driver);

        boolean actualResult = lp.isUsernameFieldDisplayed();

        Assert.assertTrue(actualResult, "Username field is not displayed");

        System.out.println("Username field verified successfully");
    }
    
    @Test(priority = 5)
    public void verifyPasswordField() {

        LoginPage lp = new LoginPage(driver);

        boolean actualResult = lp.isPasswordFieldDisplayed();

        Assert.assertTrue(actualResult, "Password field is not displayed");

        System.out.println("Password field verified successfully");
    }
    
    @Test(priority = 6)
    public void verifyLoginButton() {

        LoginPage lp = new LoginPage(driver);

        boolean actualResult = lp.isLoginButtonDisplayed();

        Assert.assertTrue(actualResult, "Login button is not displayed");

        System.out.println("Login button verified successfully");
    }
    
    @Test(priority = 7)
    public void verifyForgotPasswordLink() {

        LoginPage lp = new LoginPage(driver);

        boolean actualResult = lp.isForgotPasswordLinkDisplayed();

        Assert.assertTrue(actualResult, "Forgot Password link is not displayed");

        System.out.println("Forgot Password link verified successfully");
    }
    
    @Test(priority = 8)
    public void verifyLoginButtonClick() {

        LoginPage lp = new LoginPage(driver);
        ConfigReader config = new ConfigReader();

        // Read data from config.properties
        lp.enterUsername(config.getUsername());
        lp.enterPassword(config.getPassword());

        // Click Login
        lp.clickLoginButton();

        // Verify Dashboard
        Assert.assertTrue(lp.isDashboardDisplayed(),
                "Login failed. Dashboard is not displayed.");

        System.out.println("Login Successful");

        }
    
    // DataProvider
    @Test(dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class)
    public void verifyValidLogin(String username, String password) {

        LoginPage lp = new LoginPage(driver);

        LoggerUtility.logger.info("Entering Username");
        lp.enterUsername(username);
        LoggerUtility.logger.info("Entering Password");
        lp.enterPassword(password);
        LoggerUtility.logger.info("Clicking Login Button");
        lp.clickLogin();
        LoggerUtility.logger.info("Login Successful");

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));

        System.out.println("Login Successful");
    }
    
    
}