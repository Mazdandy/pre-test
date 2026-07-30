package stockbit.pages;

import org.openqa.selenium.By;

import stockbit.base.Base;

public class PortfolioPage extends Base {

  // TODO: here your code

  By buyButton = By.xpath("//button[text()='Buy']");
  By title = By.xpath("//h1[text()='Portfolio']");

  public void openPortfolioPage() {
    getDriver().get("https://your-web-to-test.com/portfolio");
  }

  public void clickBuyButton() {
    clickOn(buyButton);
  }

  public void verifyPortfolioPageDisplayed() {
    assertText(title, "Portfolio");
  }
}

