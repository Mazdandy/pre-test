package stockbit.step_definitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stockbit.pages.PortfolioPage;

public class PortfolioSteps {

  // PortfolioPage portfolioPage = new PortfolioPage();

  // TODO: here your code

  PortfolioPage portfolioPage = new PortfolioPage();

  @When("the user opens the portfolio page")
  public void theUserOpensThePortfolioPage() {
    portfolioPage.openPortfolioPage();
  }

  @And("the user clicks buy button")
  public void theUserClicksBuyButton() {
    portfolioPage.clickBuyButton();
  }

  @Then("the portfolio page is displayed")
  public void thePortfolioPageIsDisplayed() {
    portfolioPage.verifyPortfolioPageDisplayed();
  }
}

