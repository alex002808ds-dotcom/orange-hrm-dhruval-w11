package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddUserPage extends Utility {

    // User Role dropdown
    @CacheLookup
    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
    WebElement dropdownUserRole;

    // Employee Name input
    @CacheLookup
    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    WebElement enterEmployeeName;

    // Username input
    @CacheLookup
    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    WebElement userName;

    // Status dropdown
    @CacheLookup
    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
    WebElement dropdownStatus;

    // Password input
    @CacheLookup
    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    WebElement inputPassword;

    // Confirm Password input
    @CacheLookup
    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    WebElement inputConfirmPassword;

    // Save button
    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Save']")
    WebElement saveButton;

    // Cancel button
    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    WebElement cancelButton;

    //Add user
    @CacheLookup
    @FindBy(xpath = "//h6[normalize-space()='Add User']")
    WebElement verifyAddUserText;

    //Status
    @CacheLookup
    @FindBy(xpath = "(//i)[12]")
    WebElement statusSelect;
    public void selectUserRole(String role) {
        clickOnElement(dropdownUserRole);
        WebElement option = driver.findElement(By.xpath("//div[@role='option']/span[text()='" + role + "']"));
        clickOnElement(option);
    }

    public void enterEmployeeName(String employeeName) {
        sendTextToElement(enterEmployeeName, employeeName);
    }
    public void selectUser(String username){
        // Dynamic XPath for suggestion
        String xp = "//div[@role='option']//span[contains(text(),'" + username + "')]";

        // Wait for suggestion to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement suggestion = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']//span[contains(text(),'" + username + "')]"))
        );

        // Click the suggestion
        assert suggestion != null;
        clickOnElement(suggestion);
    }

    public void enterUsername(String username) {
        sendTextToElement(userName, username);
    }

    public void clickOnStatus(){
        clickOnElement(statusSelect);
    }
    public void selectStatus(String status) {
        clickOnElement(statusSelect);
        WebElement option = driver.findElement(By.xpath("//div[@role='listbox']//span[normalize-space()='" + status + "']"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Wait for listbox container to become visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='listbox' and contains(@class,'oxd-select-dropdown')]")
        ));

        // 3. Now wait for the specific option
        WebElement options = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='listbox']//div[@role='option']//span[normalize-space()='" + status + "']")
                )
        );

        // 4. Click the option
        assert options != null;
        clickOnElement(options);
    }

    public void enterPassword(String password) {
        sendTextToElement(inputPassword, password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        sendTextToElement(inputConfirmPassword, confirmPassword);
    }

    public void clickSave() {
        clickOnElement(saveButton);
    }

    public String setVerifyAddUserText() {
        return getTextFromElement(verifyAddUserText);
    }

    public String getSuccessMessage() {
        switchToAlert();
        System.out.println(getTextFromAlert());
        return getTextFromAlert();
    }

}
