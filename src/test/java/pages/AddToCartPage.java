package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class AddToCartPage extends BasePage {
    public AddToCartPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(id = "product_enteredQuantity_4")
    WebElement quanttityItem;
    @FindBy(id = "price-value-4")
    WebElement priceValue;
    @FindBy(id = "add-to-cart-button-4")
    WebElement addCartButton;
    @FindBy(css = "p.content a")
    WebElement shoppingCartLink;
    @FindBy(className = "product-name")
    WebElement productName;
    @FindBy(id = "itemquantity8")
    WebElement itemQuantityCart;
    @FindBy(id = "product-subtotal")
    WebElement priceItems;
    @FindBy(id = "small-searchterms")
    WebElement searchInput;
    @FindBy(css = "button.button-1.search-box-button")
    WebElement searchButton;
    @FindBy(xpath = "//button[contains(@class, 'product-box-add-to-cart-button') and contains(text(), 'Add to cart')]")
    WebElement addToCart;
    @FindBy(className = "continue-shopping-button")
    WebElement cnntinueShoppingCart;
    @FindBy(id = "terms-of-service")
    WebElement checkbox;
    @FindBy(id = "checkout")
    WebElement checkoutButton;
    SoftAssert softAssert=new SoftAssert();
    public void verifyUserCanAddItemToCartAndDetailsAreCorrect(String expectedProductName, String expectedQuantity) {
        waitForVisibility(searchInput);
        setText(searchInput, expectedProductName);
        waitForVisibility(searchButton);
        click(searchButton);
        WebElement element = driver.findElement(By.className("item-grid"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        waitForVisibility(addToCart);
        click(addToCart);
        quanttityItem.clear();
        quanttityItem.sendKeys(expectedQuantity);
        String unitPriceText = priceValue.getText().replace("$", "").trim();
        String unitPriceText2 = unitPriceText.replace("$", "").replace(",", "").trim();
        double unitPrice = Double.parseDouble(unitPriceText2);
        click(addCartButton);
        waitForVisibility(shoppingCartLink);
        click(shoppingCartLink);
        String actualProductName = productName.getText().trim();
        softAssert.assertEquals(actualProductName, expectedProductName, "❌ Product name mismatch!");
        String actualQuantity = itemQuantityCart.getAttribute("value").trim();
        softAssert.assertEquals(actualQuantity, String.valueOf(expectedQuantity), "❌ Quantity mismatch!");
        int quantity = Integer.parseInt(expectedQuantity);
        double expectedTotalPrice = unitPrice * quantity;
        String cartTotalText = priceItems.getText().replace("$", "").trim();
        double actualCartTotal = Double.parseDouble(cartTotalText);
        softAssert.assertEquals(actualCartTotal, expectedTotalPrice, "❌ Total price mismatch!");
        softAssert.assertAll();
        waitForVisibility(cnntinueShoppingCart);
        click(cnntinueShoppingCart);
        waitForVisibility(checkbox);
        click(checkbox);
        waitForVisibility(checkoutButton);
        click(checkoutButton);
    }
}
