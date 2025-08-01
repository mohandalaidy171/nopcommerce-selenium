package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class RemoveItemFromCartPage extends BasePage {
    public RemoveItemFromCartPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(className = "remove-from-cart")
    WebElement removeItem;
    @FindBy(className = "no-data")
    WebElement textData;
    SoftAssert softAssert=new SoftAssert();
    @Step("user can Remove item successfully")
    public void userIsAbleToRemoveItemSuccesfuilly(){

        waitForVisibility(removeItem);
        click(removeItem);
        waitForVisibility(textData);
        String expected="Your Shopping Cart is empty!";
        String actual=textData.getText();
        softAssert.assertEquals(actual.trim(),expected.trim());
        softAssert.assertAll();

    }
}
