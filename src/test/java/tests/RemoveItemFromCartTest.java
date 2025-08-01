package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.LogoutPage;
import pages.RemoveItemFromCartPage;

public class RemoveItemFromCartTest extends BaseTest {


    @Test(priority = 1,description = "verify User Is Able To Remove Item Succesfuilly")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify User Is Able To Remove Item Succesfuilly")
    @Story("User Remove Item From Cart")
    @Epic("User Management")
    public void verifyUserIsAbleToRemoveItemSuccesfuilly() {
        RemoveItemFromCartPage removeItemFromCartPage =new RemoveItemFromCartPage(driver);
        removeItemFromCartPage.userIsAbleToRemoveItemSuccesfuilly();

    }
}
