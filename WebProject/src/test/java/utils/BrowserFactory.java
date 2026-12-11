package utils;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

public class BrowserFactory {

    static WebDriver driver;

    public static WebDriver launchBrowser(String browserChoice, String url) {

        if ("Chrome".equalsIgnoreCase(browserChoice)) {


            ChromeOptions options = new ChromeOptions();

            options.addArguments("--incognito");

            if ("true".equalsIgnoreCase(System.getenv("GITHUB_ACTIONS"))) {
                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-gpu");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--window-size=1920,1080");
            }

                driver = new ChromeDriver(options);

            } else if ("Firefox".equalsIgnoreCase(browserChoice)) {
                driver = new FirefoxDriver();

            } else if ("Safari".equalsIgnoreCase(browserChoice)) {
                driver = new SafariDriver();

            } else {
                driver = new EdgeDriver();
            }

            driver.manage().window().maximize();

            driver.get(url);

            System.out.println("Current URL: " + driver.getCurrentUrl());

            System.out.println("Page title: " + driver.getTitle());

            System.out.println("Page source: " + driver.getPageSource());

            driver.manage().window().setSize(new Dimension(1920, 1080));

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));



        return driver;
    }


}









