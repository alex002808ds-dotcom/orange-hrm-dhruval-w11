package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ViewSystemUsersPage extends Utility {

    // System Users page title
    @CacheLookup
    @FindBy(xpath = "//h5[normalize-space()='System Users']")
    WebElement textSystemUsers;

    // Username input field
    @CacheLookup
    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    WebElement inputUsername;

    // User Role dropdown
    @CacheLookup
    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')]")
    WebElement dropdownUserRole;

    // Employee Name input field
    @CacheLookup
    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    WebElement inputEmployeeName;

    // Status dropdown
    @CacheLookup
    @FindBy(xpath = "(//i)[13]")
    WebElement dropdownStatus;

    // Search button
    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Search']")
    WebElement btnSearch;

    // Reset button
    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Reset']")
    WebElement btnReset;

    // Add button
    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Add']")
    WebElement btnAdd;

    // Delete button (top-right delete button)
    @CacheLookup
    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')]")
    WebElement btnDelete;

    //Record Found
    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='(1) Record Found']")
    WebElement recordFound;

    // Enter text in Username field
    public void enterUsername(String username) {
        sendTextToElement(inputUsername, username);
    }

    // Select User Role from dropdown
    public void selectUserRole(String role) {
        clickOnElement(dropdownUserRole);
        WebElement option = driver.findElement(By.xpath("//div[@role='option']/span[text()='" + role + "']"));
        clickOnElement(option);
    }

    // Enter Employee Name
    public void enterEmployeeName(String employeeName) {
        sendTextToElement(inputEmployeeName, employeeName);
    }

    // Select Status dropdown option
    public void selectStatus(String status) {
        clickOnElement(dropdownStatus);
        WebElement option = driver.findElement(By.xpath("//div[@role='option']/span[text()='" + status + "']"));
        clickOnElement(option);
    }

    // Click Search button
    public void clickSearchButton() {
        clickOnElement(btnSearch);
    }

    // Click Reset button
    public void clickResetButton() {
        clickOnElement(btnReset);
    }

    // Click Add button
    public void clickAddButton() {
        clickOnElement(btnAdd);
    }

    // Click Delete button
    public void clickDeleteButton() {
        clickOnElement(btnDelete);
    }

    // Verify if user is present in search results
    public boolean verifyUserInSearchResult(String username) {
        try {
            String xpath = String.format(
                    "//div[@class='oxd-table-cell oxd-padding-cell']//div[normalize-space()='%s']",
                    username
            );
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement user = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            return user.isDisplayed();
        } catch (Exception e) {
            return false; // User not found
        }
    }

    // Click checkbox for a specific user
    public void clickCheckboxForUser(String username) {
//        String xpath = String.format(
//                "//div[@class='oxd-table-row oxd-table-row--with-border' and .//div[text()='%s']]//input[@type='checkbox']",
//                username
//        );
        WebElement checkbox = driver.findElement(By.xpath("//div[@class='oxd-table-card-cell-checkbox']//label"));
        waitForElementToBeClickable(checkbox);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // Click delete button for a specific user
    public void clickDeleteButtonForUser(String username) {
        String xpath = String.format(
                "//div[@class='oxd-table-row oxd-table-row--with-border' and .//div[text()='%s']]//button[contains(@class,'oxd-icon-button') and .//i[contains(@class,'bi-trash')]]",
                username
        );
        WebElement deleteBtn = driver.findElement(By.xpath(xpath));
        waitForElementToBeClickable(deleteBtn);
        deleteBtn.click();
    }

    // Confirm deletion
    public void confirmDelete() {
        WebElement confirmBtn = driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete']"));
        waitForElementToBeClickable(confirmBtn);
        confirmBtn.click();
    }

    // Check if user is present
    public boolean isUserPresent(String username) {
        String xpath = String.format(
                "//div[@class='oxd-table-cell oxd-padding-cell']//div[normalize-space()='%s']",
                username
        );
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            return true; // User found
        } catch (TimeoutException e) {
            return false; // User not found
        }
    }
    public String foundRecordText(){
        return getTextFromElement(recordFound);
    }

    public void selectEmpName(String empname){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Locate the option in the dropdown by visible text and click it
        String optionXpath = String.format("//div[contains(@class,'oxd-autocomplete-dropdown')]//span[contains(text(), '%s')]", empname);
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
//        waitForElementToBeClickable();
        option.click();
    }

}
