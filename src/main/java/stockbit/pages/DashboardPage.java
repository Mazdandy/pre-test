package stockbit.pages;

import org.openqa.selenium.By;
import stockbit.base.Base;

public class DashboardPage extends Base {
    private final By loginButton = By.xpath("//a[@data-cy='landing-login-button']");
    private final By labelTrendingStock = By.xpath("//p[text()='Trending Stocks']");
    // TODO: here your code

    public void openLoginPage() {
        clickOn(loginButton);
    }
    public void haveTrandingStockLabel() throws InterruptedException {
        waitElement(labelTrendingStock);
    }
}
