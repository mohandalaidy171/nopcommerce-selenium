package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.LogoutPage;

public class LogoutTest extends BaseTest {


    @Test(priority = 1,description = "verify logout feature working correctly")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify logout feature working correctly")
    @Story("User Logout")
    @Epic("User Management")
    public void verifyLogoutFeatureWorkingCorrectly() {
        LogoutPage logoutPage=new LogoutPage(driver);
        logoutPage.logoutFeatureWorkCorrectly();

    }
}
