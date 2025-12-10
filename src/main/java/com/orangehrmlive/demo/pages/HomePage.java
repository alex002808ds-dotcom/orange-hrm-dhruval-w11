package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class HomePage extends Utility {

    // -----------------home page locator------------------------------
    @CacheLookup
    @FindBy(xpath = "//img[@alt='client brand banner']")
    WebElement logoHRM;

    @CacheLookup
    @FindBy(xpath = "//li[1]//a[1]//span[1]")
    WebElement adminTab;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='PIM']")
    WebElement tabPIM;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='Leave']")
    WebElement tabLeave;

    @CacheLookup
    @FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
    WebElement tabDashboard;

    @CacheLookup
    @FindBy(xpath = "//h6[normalize-space()='Dashboard']")
    WebElement welcomeText;

    @CacheLookup
    @FindBy(css = ".oxd-userdropdown-name")
    WebElement accountLogo;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Logout']")
    WebElement logOut;

    // -----------------Home page methods------------------------------
    public void clickAdminTab() {
        //waitForElementToBeClickable(adminTab);
        waitUntilVisibilityOfElementLocated(By.xpath("//li[1]//a[1]//span[1]"),60);
        clickOnElement(adminTab);
    }

    public void clickPIMTab() {
        clickOnElement(tabPIM);
    }

    public void clickLeaveTab() {
        clickOnElement(tabLeave);
    }

    public void clickDashboardTab() {
        clickOnElement(tabDashboard);
    }

    public void isLogoDisplayed() {
        Assert.assertTrue(verifyThatElementIsDisplayed(logoHRM),
                "Logo Not displayed");
    }

    public String getDashBoardTextAfterLogin(){
        return getTextFromElement(welcomeText);
    }

    public void clickOnMyAccount(){
        clickOnElement(accountLogo);
    }

    public void clickOnLogout(){
        clickOnElement(logOut);
    }
}
