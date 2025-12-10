package com.orangehrmlive.demo.steps;

import com.orangehrmlive.demo.pages.HomePage;
import com.orangehrmlive.demo.pages.LoginPage;
import com.orangehrmlive.demo.utilities.Utility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

    public class LoginSteps {

        LoginPage loginPage = new LoginPage();
        HomePage homePage = new HomePage();
        Utility utility=new Utility();

        // ---------------- COMMON STEPS ----------------

        @Given("the user is on the login page")
        public void theUserIsOnTheLoginPage() {
            // Usually open browser & navigate, if needed
        }

        @When("the user enters username {string}")
        public void theUserEntersUsername(String username) {
            loginPage.enterUserName(username);
        }

        @When("the user enters password {string}")
        public void theUserEntersPassword(String password) {
            loginPage.enterPassword(password);
        }

        @When("the user clicks the login button")
        public void theUserClicksTheLoginButton() {
            loginPage.clickLoginButton();
        }

        // ---------------- TEST 1: Dashboard after login ----------------

        @Then("the user should see the dashboard")
        public void theUserShouldSeeTheDashboard() {
            utility.verifyText(homePage.getDashBoardTextAfterLogin(), "Dashboard","Dashboard not displayed");
        }

        // ---------------- TEST 2: Logo displayed ----------------

        @Then("the logo should be displayed on the home page")
        public void theLogoShouldBeDisplayedOnTheHomePage() {
            homePage.isLogoDisplayed();
        }

        // ---------------- TEST 3: Logout ----------------

        @When("the user clicks on My Account")
        public void theUserClicksOnMyAccount() {
            homePage.clickOnMyAccount();
        }

        @When("the user clicks on Logout")
        public void theUserClicksOnLogout() {
            homePage.clickOnLogout();
        }

        @Then("the login panel should be visible")
        public void theLoginPanelShouldBeVisible() {
            loginPage.loginPanelVisible();
        }

        // ---------------- TEST 4: Invalid Credentials ----------------

        @Then("an error message {string} should be displayed")
        public void anErrorMessageShouldBeDisplayed(String errorMessage) {
            loginPage.verifyErrorMessageWithInvalidCredentials("", "", errorMessage);
        }
    }

