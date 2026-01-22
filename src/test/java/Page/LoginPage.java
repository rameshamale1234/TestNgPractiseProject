package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class LoginPage{
	
    private WebDriver driver;


    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By EmailIDField = By.xpath("//input[@data-qa='login-email']");
    By passwordInput = By.xpath("//input[@data-qa='login-password']");
    By loginButton = By.xpath("//button[@data-qa='login-button']");


    public void enterEmail(String email) {
        driver.findElement(EmailIDField).clear();
        driver.findElement(EmailIDField).sendKeys(email);
    }

    public void enterPassword(String password) {
    	driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
    
   

    
}
