package stockbit.step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stockbit.pages.DashboardPage;
import stockbit.pages.LoginPage;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();

    @When("the user enters valid credentials")
    public void theUserEntersValidCredentials() {
        loginPage.enterValidCredentials();
    }
}
