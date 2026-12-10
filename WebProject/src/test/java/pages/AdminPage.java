package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class AdminPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By menuDropdown = By.cssSelector("button.user-pill");
    private By adminPanelOption = By.xpath("//button[contains(@class,'nav-dropdown-item') and contains(normalize-space(.),'Admin Panel')]");
    private By approvalsButton = By.xpath("//button[contains(normalize-space(.),'Approvals')]");

    public AdminPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickUserManagementButton() {
        By userManagementButton = By.xpath("//button[contains(normalize-space(.),'User Management')]");
        wait.until(ExpectedConditions.elementToBeClickable(userManagementButton)).click();
    }


    public void clickMenuDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(menuDropdown)).click();
    }

    public void clickAdminPanelOption() {
        wait.until(ExpectedConditions.elementToBeClickable(adminPanelOption)).click();
    }

    public void clickApprovalsButton() {
        wait.until(ExpectedConditions.elementToBeClickable(approvalsButton)).click();
    }

    public void searchUserByEmail(String email) {
        By searchField = By.cssSelector("input[placeholder*= 'Search by name or email']");
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
        searchInput.clear();
        searchInput.sendKeys(email);
    }


    public void approveUser(String email) {
        By approveButton = By.xpath("//button[contains(normalize-space(.), 'Approve')]");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(approveButton));
        button.click();

    }

    public void clicksUserButton() {
        By userButton = By.xpath("//button[contains(normalize-space(.), 'Users')]");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(userButton));
        button.click();
    }


    public void searcUsersOnUsersPage(String email) {
        By searchField = By.cssSelector("input[placeholder*= 'Search users']");
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));
        searchInput.clear();
        searchInput.sendKeys(email);
    }


    public void changeUserRoleToAdmin(String email) throws InterruptedException {
        By userRow = By.xpath("//table[contains(@class,'users-table')]//tr[.//td[contains(normalize-space(),'" + email + "')]]");

        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(userRow));

        WebElement roleDropdown = row.findElement(By.xpath("./td[4]//select"));
        Thread.sleep(3000);


        Actions actions = new Actions(driver);

        roleDropdown.click();
        Thread.sleep(5000);

        roleDropdown.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(2000);

        roleDropdown.sendKeys(Keys.ENTER);
        Thread.sleep(2000);

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        Thread.sleep(3000);// Wait for the role change to be processed
    }













    }
