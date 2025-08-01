package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.LogoutPage;
import pages.SignUpPage;

public class SignUpTest extends BaseTest {


    @Test(priority = 1,description = "Verify user registration functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verify if a user can register successfully")
    @Story("User Registration")
    @Epic("User Management")
    public void checkSuccessfulUserRegistrationWithValidData() {
        SignUpPage signUpPage = new SignUpPage(driver);
        LogoutPage logoutPage = new LogoutPage(driver);

        String firstName = excel2.getCellData("signUpData", 0, 1);
        String lastName = excel2.getCellData("signUpData", 1, 1);
        String email = excel2.getCellData("signUpData", 2, 1);
        String companyName = excel2.getCellData("signUpData", 3, 1);
        String password = excel2.getCellData("signUpData", 4, 1);
        String configPassword = excel2.getCellData("signUpData", 5, 1);
        signUpPage.successfulUserRegistrationWithValidData(firstName, lastName, email, companyName, password, configPassword);

   }
//    @Test(priority = 2,description = "Verify user cannot register with existing email")
//    @Severity(SeverityLevel.MINOR)
//    @Description("Test to verify if a user cannot register with existing email")
//    @Story("User Registration")
//    @Epic("User Management")
//    public void checkSuccessfulUserRegistrationWithExistingEmail() {
//        SignUpPage signUpPage = new SignUpPage(driver);
//        LogoutPage logoutPage=new LogoutPage(driver);
//
//        String firstName=excel2.getCellData("signUpData",0,1);
//        String lastName=excel2.getCellData("signUpData",1,1);
//        String email=excel2.getCellData("signUpData",2,1);
//        String companyName=excel2.getCellData("signUpData",3,1);
//        String password=excel2.getCellData("signUpData",4,1);
//        String configPassword=excel2.getCellData("signUpData",5,1);
//        signUpPage.cannotSuccessfulUserRegistrationWithExistingEmail(firstName,lastName,email,companyName,password,configPassword);
//        logoutPage.logoutFeatureWorkCorrectly();
//
//    }
//    @Test(priority = 2,description = "Verify user cannot register with conformation password not matching original password ")
//    @Severity(SeverityLevel.MINOR)
//    @Description("Test to verify if a user cannot register with conformation password not matching original password")
//    @Story("User Registration")
//    @Epic("User Management")
//    public void checkUserCannotRegistrationWithConformationPasswordNotMatchingOriginalPassword() {
//        SignUpPage signUpPage = new SignUpPage(driver);
//        LogoutPage logoutPage=new LogoutPage(driver);
//
//        String firstName=excel2.getCellData("signUpData",0,1);
//        String lastName=excel2.getCellData("signUpData",1,1);
//        String email=excel2.getCellData("signUpData",2,1);
//        String companyName=excel2.getCellData("signUpData",3,1);
//        String password=excel2.getCellData("signUpData",4,1);
//        String configPassword="9247543958o43";
//        signUpPage.userCannotRegistrationWithConformationPasswordNotMatchingOriginalPassword(firstName,lastName,email,companyName,password,configPassword);
//        logoutPage.logoutFeatureWorkCorrectly();
//
//    }

}
