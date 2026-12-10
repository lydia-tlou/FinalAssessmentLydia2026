package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import java.time.Duration;



public class Base {


    public static WebDriver driver;
    public static WebDriverWait wait;

    public  HomePage homePage;
    public  LoginPage loginPage;
    public AdminPage adminPage;



    @BeforeClass
    public void setUpBrowser() {
        driver = utils.BrowserFactory.launchBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver, wait);
        adminPage = new AdminPage(driver, wait);


    }


}

