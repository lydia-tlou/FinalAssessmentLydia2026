package tests;

import org.testng.annotations.Test;
import testdata.TestData;
import utils.Base;

public class AdminLoginTest extends Base {

        @Test(dependsOnMethods = "tests.UserRegistrationTest.registerNewUserTest")
        public void adminLoginTest() throws InterruptedException {

            homePage.clickMainLoginButton();
            Thread.sleep(1500);

            loginPage.enterEmail("titi@gmail.com");
            Thread.sleep(2000);

            loginPage.enterPassword("tlou@97LT");
            Thread.sleep(2000);

            loginPage.clickLoginButton();
            Thread.sleep(2000);

            adminPage.clickMenuDropdown();
            Thread.sleep(2000);

            adminPage.clickAdminPanelOption();
            Thread.sleep(2000);

            adminPage.clickApprovalsButton();
            Thread.sleep(2000);

            adminPage.searchUserByEmail(TestData.newUserEmail);
            Thread.sleep(2000);

            adminPage.approveUser(TestData.newUserEmail);
            Thread.sleep(2000);

            adminPage.clicksUserButton();
            Thread.sleep(2000);

            adminPage.searcUsersOnUsersPage(TestData.newUserEmail);
            Thread.sleep(2000);

            adminPage.changeUserRoleToAdmin(TestData.newUserEmail);
            Thread.sleep(5000);





    }
}
