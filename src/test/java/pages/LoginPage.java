package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "ico-login")
    WebElement iconLogin;


    @FindBy(id = "Email")
    WebElement emailField;

    @FindBy(id = "Password")
    WebElement passwordField;

    @FindBy(id = "RememberMe")
    WebElement rememberMe;

    @FindBy(css = "button.login-button")
    WebElement loginButton;
    @FindBy(className = "Email-error")
    WebElement errorText;
    @FindBy(css = "div.message-error.validation-summary-errors")
    WebElement errorMessage;

    SoftAssert softAssert=new SoftAssert();

    @Step("Login with valid data")
    public void loginWithValidCredentials(String email,String password) {
        waitForVisibility(iconLogin);
        click(iconLogin);
        waitForVisibility(emailField);
        setText(emailField, email);
        waitForVisibility(passwordField);
        setText(passwordField, password);
        waitForVisibility(rememberMe);
        click(rememberMe);
        waitForVisibility(loginButton);
        click(loginButton);
    }

    @Step("Login with invalid data")
    public void loginWithInvalidPassword(String email,String password) {
        driver.navigate().refresh();
        waitForVisibility(iconLogin);
        click(iconLogin);
        waitForVisibility(emailField);
        setText(emailField, email);
        waitForVisibility(rememberMe);
        waitForVisibility(passwordField);
        setText(passwordField, password);
        click(rememberMe);
        waitForVisibility(loginButton);
        click(loginButton);
        String actual = getText(errorMessage);
        String expected = "Login was unsuccessful. Please correct the errors and try again.";
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();
    }

    @Step("Login with empty fields")
    public void loginWithEmptyFields(String email) {
        driver.navigate().refresh();
        waitForVisibility(iconLogin);
        click(iconLogin);
        waitForVisibility(emailField);
        setText(emailField,email);
        click(rememberMe);
        waitForVisibility(loginButton);
        click(loginButton);
        String actual = getText(errorText);
        String expected = "Please enter your email";
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();
    }
}
