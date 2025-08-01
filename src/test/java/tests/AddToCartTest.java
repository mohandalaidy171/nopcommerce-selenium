package tests;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import pages.AddToCartPage;
import pages.RemoveItemFromCartPage;

public class AddToCartTest extends BaseTest {
    @Test(priority = 1,description = "verifyUserCanAddItemToCartAndDetailsAreCorrect")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test to verifyUserCanAddItemToCartAndDetailsAreCorrect")
    @Story("User Add To Cart Cart")
    @Epic("User Management")
    public void verifyUserCanAddItemToCartAndDetailsAreCorrect() {
        AddToCartPage addToCartPage =new AddToCartPage(driver);

        String textItem=excel2.getCellData("searchItem",0,1);
        String rawQty = excel2.getCellData("searchItem", 2, 1);  // → "3.0"
        int qty = (int) Double.parseDouble(rawQty);              // → 3
        String quantity = String.valueOf(qty);
        addToCartPage.verifyUserCanAddItemToCartAndDetailsAreCorrect(textItem,quantity);

    }
}
