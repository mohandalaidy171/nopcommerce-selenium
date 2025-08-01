package pages;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;

public class SignUpPage extends BasePage {
    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "ico-register")
    WebElement iconRegister;


    @FindBy(id = "gender-male")
    WebElement radioButtonGender;

    @FindBy(id = "FirstName")
    WebElement firstName;

    @FindBy(id = "LastName")
    WebElement lastName;

    @FindBy(id = "Email")
    WebElement emailAddress;

    @FindBy(id = "Company")
    WebElement companyName;

    @FindBy(id = "Password")
    WebElement password;

    @FindBy(id = "ConfirmPassword")
    WebElement confPassword;

    @FindBy(id = "register-button")
    WebElement registerSubmitButton;
    @FindBy(className = "result")
    WebElement textRes;
    @FindBy(className = "ico-login")
    WebElement loginIcon;
    @FindBy(id = "ConfirmPassword-error")
    WebElement confMessage2;
    @FindBy(css = "div.message-error.validation-summary-errors li")
    WebElement emailAlreadyExistsMessage;

    SoftAssert softAssert=new SoftAssert();

    @Step("Register user with valid data: {fName} {lName}, Email: {email}")
    public void successfulUserRegistrationWithValidData(String fName, String lName, String email, String cName, String pass, String cPassword) {
       waitForVisibility(iconRegister);
       click(iconRegister);
        waitForVisibility(radioButtonGender);
        click(radioButtonGender);
        waitForVisibility(firstName);
        setText(firstName, fName);
        waitForVisibility(lastName);
        setText(lastName, lName);
        waitForVisibility(emailAddress);
        setText(emailAddress, email);
        waitForVisibility(companyName);
        setText(companyName, cName);
        waitForVisibility(password);
        setText(password, pass);
        waitForVisibility(confPassword);
        setText(confPassword, cPassword);
        waitForVisibility(registerSubmitButton);
        click(registerSubmitButton);
        waitForVisibility(textRes);
        String actual = getText(textRes);
        String expected = "Your registration completed";
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();

    }
    @Step("Register user with invalid data: {fName} {lName}, Email: {email}")
    public void cannotSuccessfulUserRegistrationWithExistingEmail(String fName, String lName, String email, String cName, String pass, String cPassword) {
        waitForVisibility(iconRegister);
        click(iconRegister);
        waitForVisibility(radioButtonGender);
        click(radioButtonGender);
        waitForVisibility(firstName);
        setText(firstName, fName);
        waitForVisibility(lastName);
        setText(lastName, lName);
        waitForVisibility(emailAddress);
        setText(emailAddress, email);
        waitForVisibility(companyName);
        setText(companyName, cName);
        waitForVisibility(password);
        setText(password, pass);
        waitForVisibility(confPassword);
        setText(confPassword, cPassword);
        waitForVisibility(registerSubmitButton);
        click(registerSubmitButton);
        waitForVisibility(textRes);
        String actual = getText(emailAlreadyExistsMessage);
        String expected = "The specified email already exists";
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();

    }
    @Step("Register user with invalid data: {fName} {lName}, Email: {email}")

    public void userCannotRegistrationWithConformationPasswordNotMatchingOriginalPassword(String fName, String lName, String email, String cName, String pass, String cPassword){
        waitForVisibility(iconRegister);
        click(iconRegister);
        waitForVisibility(radioButtonGender);
        click(radioButtonGender);
        waitForVisibility(firstName);
        setText(firstName, fName);
        waitForVisibility(lastName);
        setText(lastName, lName);
        waitForVisibility(emailAddress);
        setText(emailAddress, email);
        waitForVisibility(companyName);
        setText(companyName, cName);
        waitForVisibility(password);
        setText(password, pass);
        waitForVisibility(confPassword);
        setText(confPassword, cPassword);
        waitForVisibility(registerSubmitButton);
        click(registerSubmitButton);
        waitForVisibility(textRes);
        String actual = getText(confMessage2);
        String expected = "The password and confirmation password do not match.";
        softAssert.assertEquals(actual, expected);
        softAssert.assertAll();

    }
}
