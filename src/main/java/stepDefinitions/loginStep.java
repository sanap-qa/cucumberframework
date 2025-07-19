package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginPage;

import java.io.IOException;

public class loginStep {
    @Given("i am in the login page")
    public void iAmInTheLoginPage() throws InterruptedException, IOException {
        loginPage.setUp();


    }

// @When("login with valid username and valid password")
//    public void loginWithValidUsernameAndValidPassword() throws InterruptedException {
//       loginPage.login();
//    }

    @Then("successful login")
    public void successfulLogin() {
        loginPage.homePageNavigation();

    }

    @When("login with invalid username and valid password")
      public void loginWithInvalidUsernameAndValidPassword() throws InterruptedException, IOException {
      loginPage.setUp();
//        loginPage.login();

    }

    @Then("login failed")
    public void loginFailed()
    {
        loginPage.homePageNavigation();
    }

    @When("login with valid username {string} and valid password {string}")
    public void loginWithValidUsernameAndValidPassword(String username, String password) throws InterruptedException {
        loginPage.login(username,password);
    }

    @When("login with invalid username {string} and valid password {string}")
    public void loginWithInvalidUsernameAndValidPassword(String username, String password) throws InterruptedException {

        loginPage.login(username,password);
    }

    @Then("successful login or unsuccessful login")
    public void successful_login_or_unsuccessful_login() {
        // Write code here that turns the phrase above into concrete actions
        loginPage.homePageNavigation();
    }



    @When("login with a {} & a {}")
    public void loginWithAA(String username, String password) throws InterruptedException {
        loginPage.login(username,password);
    }
    @Then("successful login or unsuccesful login")
    public void successfulLoginOrUnsuccesfulLogin() {
        loginPage.homePageNavigation();
    }
}
