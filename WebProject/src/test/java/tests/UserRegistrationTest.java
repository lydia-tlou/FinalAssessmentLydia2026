package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
 import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import testdata.TestData;

import java.time.Duration;

public class UserRegistrationTest {

    @Test
    public void registerNewUserTest() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));



        try {
            //Open website
            driver.manage().window().maximize();

            driver.get("https://ndosisimplifiedautomation.vercel.app/");

            HomePage homePage = new HomePage(driver);

            homePage.clickMainLoginButton();
            Thread.sleep(1500);




            //Click on the sign-up toggle to open the registration form
            WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("signup-toggle")));

            signUpButton.click();


            System.out.println("Sign Up Here clicked");


            //Wait until registration form is visible
            WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='First Name']")));
            System.out.println("Registration form is now visible");

            //Generate unique user details
            String firstName = "Leago";
            String lastName = "Maja";
            String email = "leago" + System.currentTimeMillis() + "@gmail.com";
            TestData.newUserEmail = email;
            String password = "Test@12345";
            TestData.newUserPassword = password;

            //Enter registration details
            firstNameField.sendKeys(firstName);
            Thread.sleep(1500);

            driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys(lastName);
            Thread.sleep(1500);

            driver.findElement(By.id("register-email")).sendKeys(email);
            Thread.sleep(1500);

            driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys(password);
            Thread.sleep(1500);

            driver.findElement(By.cssSelector("input[placeholder='Confirm Password']")).sendKeys(password);
            Thread.sleep(1500);

            //Select group
            Select group = new Select(driver.findElement(By.id("register-group")));
            Thread.sleep(1500);

            group.selectByVisibleText("Do Not Use (2026)");

            //Sumbit registration
            WebElement createAccount = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Create Account']")));

            createAccount.click();
            Thread.sleep(2000);

            //verify registration alert
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String message = alert.getText();

            System.out.println("Alert message: " + message);

            Assert.assertTrue(message.toLowerCase().contains("registration submitted successful"), "Registration alert message does not indicate registration success.");

            alert.accept();

            System.out.println("Registration successful");
            System.out.println("Registered email: " + email);


        }finally {
           // driver.quit();
        }



    }

}
