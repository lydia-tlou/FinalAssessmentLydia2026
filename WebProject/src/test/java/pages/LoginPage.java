package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    WebDriverWait wait;

    static By emailField = By.id("login-email");
    static By passwordField = By.id("login-password");
    static By loginButton = By.id("login-submit");


    //Sign Up Here on the login form
    By signUpHere = By.xpath("//div[@class='login-form']/div[@class='login-form__footer']/span[contains(text(),'Sign Up Here')]");

    public LoginPage(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    public void clickSignUpHere() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpHere)).click();

    }

    public void enterEmail(String email){
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    public void enterPassword(String password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }

    public void clickLoginButton(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

}
