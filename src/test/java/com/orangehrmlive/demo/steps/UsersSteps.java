package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.pages.*;
import com.orangehrmlive.demo.utilities.Utility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UsersSteps {

    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();
    AdminPage adminPage = new AdminPage();
    ViewSystemUsersPage viewSystemUsersPage = new ViewSystemUsersPage();
    AddUserPage addUserPage = new AddUserPage();
    Utility utitlity = new Utility();

    // -------------------- COMMON LOGIN STEPS --------------------

    @Given("the admin is on the login page")
    public void theAdminIsOnTheLoginPage() {
        // Open browser + navigate (if needed)
    }

    @When("the admin enters username {string}")
    public void theAdminEntersUsername(String username) {
        loginPage.enterUserName(username);
    }

    @When("the admin enters password {string}")
    public void theAdminEntersPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("the admin clicks on the login button")
    public void theAdminClicksOnTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @When("the admin navigates to the Admin System Users page")
    public void theAdminNavigatesToTheAdminSystemUsersPage() {
        homePage.clickAdminTab();
        adminPage.verifySystemUserText();
    }

    // -------------------- TEST 1: ADD USER --------------------

    @When("the admin clicks on Add User button")
    public void theAdminClicksOnAddUserButton() {
        viewSystemUsersPage.clickAddButton();
    }

    @When("the admin fills the Add User form with role {string}, employee {string}, status {string}")
    public void theAdminFillsTheAddUserForm(String role, String employee, String status) {
        addUserPage.selectUserRole(role);
        addUserPage.enterEmployeeName(employee);
        addUserPage.selectUser(employee);
        addUserPage.enterUsername(utitlity.generateUsername());
        addUserPage.selectStatus(status);
        addUserPage.enterPassword("Pass123");
        addUserPage.enterConfirmPassword("Pass123");
    }

    @When("the admin saves the new user")
    public void theAdminSavesTheNewUser() {
        addUserPage.clickSave();
    }

    @Then("a success message {string} should be displayed")
    public void aSuccessMessageShouldBeDisplayed(String message) {
        addUserPage.getSuccessMessage();
    }


    // -------------------- TEST 2: SEARCH USER --------------------

    @When("the admin searches for username {string} with role {string} and status {string}")
    public void theAdminSearchesForUsernameWithRoleAndStatus(String uname, String role, String status) {
        viewSystemUsersPage.enterUsername(uname);
        viewSystemUsersPage.selectUserRole(role);
        viewSystemUsersPage.selectStatus(status);
        viewSystemUsersPage.clickSearchButton();
    }

    @Then("the user {string} should be displayed in search results")
    public void theUserShouldBeDisplayedInSearchResults(String uname) {
        viewSystemUsersPage.verifyUserInSearchResult(uname);
    }


    // -------------------- TEST 3: DELETE USER --------------------

    @When("the admin selects user {string} from the result")
    public void theAdminSelectsUserFromTheResult(String uname) {
        viewSystemUsersPage.clickCheckboxForUser(uname);
    }

    @When("the admin deletes the user {string}")
    public void theAdminDeletesTheUser(String uname) {
        viewSystemUsersPage.clickDeleteButtonForUser(uname);
        viewSystemUsersPage.confirmDelete();
    }

    @Then("the user {string} should not exist in the system")
    public void theUserShouldNotExistInTheSystem(String uname) {
        assert !viewSystemUsersPage.isUserPresent(uname);
    }


    // -------------------- TEST 4: VERIFY RECORD FOUND --------------------

    @Then("the system should show message {string}")
    public void theSystemShouldShowMessage(String message) {
        viewSystemUsersPage.foundRecordText();
    }


    @And("the admin clicks the search button")
    public void theAdminClicksTheSearchButton() {
        viewSystemUsersPage.clickSearchButton();
    }


    @And("the admin enters employee name {string}")
    public void theAdminEntersEmployeeName(String employeeName) {
        viewSystemUsersPage.enterEmployeeName(employeeName);
    }
}

