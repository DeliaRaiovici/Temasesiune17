
package com.delia.hapifyme.stepdefinitions;

import com.delia.hapifyme.pages.LoginPage;
import com.delia.hapifyme.pages.FeedPage;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final FeedPage feedPage = new FeedPage();

    @Given("I am on the login page")
    public void iAmOnLoginPage() {
        loginPage.openLogin();
    }

    @When("I login with email {string} and password {string}")
    public void iLoginWithEmailAndPassword(String email, String password) {
        loginPage.login(email, password);
    }

    @Then("I should see a login error containing {string}")
    public void iShouldSeeLoginErrorContaining(String expected) {
        Assert.assertTrue(loginPage.getError().contains(expected));
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
        Assert.assertTrue("User menu not visible after login", loginPage.isLoggedIn());
        feedPage.openFeed();
    }
}
