package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SearchPage;

public class SearchTest extends BaseTest {

    @Test(priority = 1,description = "verify Search Item Functionality Working Correctly")
    @Severity(SeverityLevel.MINOR)
    @Description("Test to verify Search Item Functionality Working Correctly")
    @Story("User Search")
    @Epic("User Management")
    public void verifySearchItemFunctionalityWorkingCorrectly() {
        SearchPage searchPage = new SearchPage(driver);
        String textItem=excel2.getCellData("searchItem",0,1);
        searchPage.searchItemFunctionalityWorkingCorrectly(textItem);

    }
    @Test(priority = 2,description = "verify Search With Invalid Input Shows No Results")
    @Severity(SeverityLevel.MINOR)
    @Description("verify Search With Invalid Input Shows No Results")
    @Story("User Search")
    @Epic("User Management")
    public void verifySearchWithInvalidInputShowsNoResults() {
        SearchPage searchPage = new SearchPage(driver);
        String textItem=excel2.getCellData("searchItem",1,1);
        searchPage.searchWithInvalidInputShowsNoResults(textItem);

    }
}
