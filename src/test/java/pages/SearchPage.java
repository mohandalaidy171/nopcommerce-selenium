package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class SearchPage extends BasePage {
    public SearchPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(id = "small-searchterms")
    WebElement searchInput;
    @FindBy(css = "button.button-1.search-box-button")
    WebElement searchButton;

    @FindBy(xpath = "(//h2[@class='product-title']/a)[1]")
    WebElement firstProductLink;
    @FindBy(className = "no-result")
    WebElement errorMessage;
SoftAssert softAssert=new SoftAssert();
    @Step("user can search item successfully")
public void searchItemFunctionalityWorkingCorrectly(String itemText){

         waitForVisibility(searchInput);
         setText(searchInput, itemText);
         waitForVisibility(searchButton);
         click(searchButton);
         String expected = itemText;
        waitForVisibility(firstProductLink);
        String actual = getText(firstProductLink);
         softAssert.assertEquals(actual, expected);
         softAssert.assertAll();

   }
    public void searchWithInvalidInputShowsNoResults(String itemText){

        waitForVisibility(searchInput);
        setText(searchInput, itemText);
        waitForVisibility(searchButton);
        click(searchButton);
        String expected = "No products were found that matched your criteria.";
        waitForVisibility(errorMessage);
        String actual = getText(errorMessage);
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();

    }
}
