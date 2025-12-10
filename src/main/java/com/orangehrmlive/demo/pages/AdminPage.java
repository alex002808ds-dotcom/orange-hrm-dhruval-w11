package com.orangehrmlive.demo.pages;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends Utility {

    // -----------------Admin page locator------------------------------

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='User Management']")
    WebElement tabUserManagement ;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='Job']")
    WebElement tabJob;

    @CacheLookup
    @FindBy(xpath = "//span[normalize-space()='Organization']" )
    WebElement tabOrganization;

    @CacheLookup
    @FindBy(xpath="//h5[normalize-space()='System Users']")
    WebElement verifySystemUsersText;

    // -----------------Admin page methods------------------------------
    public void clickUserManagement(){
        clickOnElement(tabUserManagement);
    }

    public void clickJobTab(){
        clickOnElement(tabJob);
    }

    public void clickOrganizationTab(){
        clickOnElement(tabOrganization);
    }
    public String verifySystemUserText(){
        return getTextFromElement(verifySystemUsersText);
    }
}
