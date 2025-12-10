package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Utility {

    // -----------------login page locator------------------------------
    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameInput;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordInput;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton;

    @CacheLookup
    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
    WebElement forgotPasswordLink;

    @CacheLookup
    @FindBy(xpath = "//h5[normalize-space()='Login']")
    WebElement loginTitle;

    @CacheLookup
    @FindBy(xpath = "//div[@class='orangehrm-login-slot']")
    WebElement loginPanel;

    @CacheLookup
    @FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
    WebElement errorUserNamePasswordNull;

    @CacheLookup
    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
    WebElement invalidUserDetails;

    // -----------------login page methods------------------------------
    public void getLoginPa(){
        getTextFromElement(loginTitle);
    }

    public void enterUserName(String username){
        sendTextToElement(usernameInput,username);
    }
    public void enterPassword(String pwd){
        sendTextToElement(passwordInput,pwd);
    }

    public void clickLoginButton(){
        clickOnElement(loginButton);
    }

    public void clickOnForgotPasswordLink(){
        clickOnElement(forgotPasswordLink);
    }

    public void loginPanelVisible(){
        verifyThatElementIsDisplayed(loginPanel);
    }

    public void verifyErrorMessageWithInvalidCredentials(String username , String password,String errorMessage) {
        if (username.isBlank() || password.isBlank()) {
            verifyText(getTextFromElement(errorUserNamePasswordNull), errorMessage," Username or Password cannot be empty");
        } else {
            verifyText(getTextFromElement(invalidUserDetails), errorMessage," Invalid credentials");
    }
    }

}
