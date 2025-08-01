package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SignUpPage;

public class LoginTest extends BaseTest {

    @Test(priority = 1,description = "verify Login With Valid Credantials")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify Login With Valid Credantials")
    @Story("User Login")
    @Epic("User Management")
    public void verifyLoginWithValidCredantials() {
        LoginPage loginPage = new LoginPage(driver);
        String email=excel2.getCellData("signUpData",2,1);
        String password=excel2.getCellData("signUpData",4,1);
        loginPage.loginWithValidCredentials(email,password);

    }
//    @Test(priority = 2,description = "verify Login With InValid Credantials")
//    @Severity(SeverityLevel.MINOR)
//    @Description("Test to verify Login With InValid Credantials")
//    @Story("User Login")
//    @Epic("User Management")
//    public void verifyLoginWithInValidCredantials() {
//        LoginPage loginPage = new LoginPage(driver);
//        String email=excel2.getCellData("signUpData",2,1);
//        String password="7382382";
//        loginPage.loginWithInvalidPassword(email,password);
//
//    }
//    @Test(priority = 3,description = "verify Login When leave password field left")
//    @Severity(SeverityLevel.MINOR)
//    @Description("Test to verify Login When leave password field left")
//    @Story("User Login")
//    @Epic("User Management")
//    public void verifyLoginWhenLeavePasswordFieldLeft() {
//        LoginPage loginPage = new LoginPage(driver);
//        String email=excel2.getCellData("signUpData",2,1);
//        loginPage.loginWithEmptyFields(email);
//
//    }
}
