package stockbit.step_definitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stockbit.pages.DashboardPage;

public class DashboardSteps {
    private final DashboardPage dashboardPage = new DashboardPage();
    // DashboardPage dashboardPage = new DashboardPage();
    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
          dashboardPage.openLoginPage();
    }
    @Then("the user see trending stocks")
    public void theUserSeeTrendingStocks() throws InterruptedException {
        dashboardPage.haveTrandingStockLabel();

    }

}
