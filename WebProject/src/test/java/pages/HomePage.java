package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    static WebDriver driver;

    static By homeScreen_xpath = By.xpath("//button[@class='nav-item active']/span[contains(text(),'Home')]");
    static By mainLoginButton_xpath = By.xpath("//div[contains(@class,'nav-user-section')]/button[contains(.,'Login')]");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }



    public void verifyHomeScreenContent() {
        System.out.println("HomePage driver = " + driver);
        driver.findElement(homeScreen_xpath).isDisplayed();

    }


    public void clickMainLoginButton(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(mainLoginButton_xpath)).click();


    }





}
