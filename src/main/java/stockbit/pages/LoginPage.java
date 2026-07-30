package stockbit.pages;

import org.openqa.selenium.By;
import stockbit.base.Base;
import stockbit.utils.Utils;

public class LoginPage extends Base {

  private final By emailField = By.xpath("//input[@id='username']");
  private final By passwordField = By.xpath("//input[@id='password']");
  private final By loginButton = By.xpath("//button[@id = 'email-login-button']");


  public void enterValidCredentials() {
    typeOn(emailField, Utils.getEnv("EMAIL"));
    typeOn(passwordField, Utils.getEnv("PASSWORD"));
    clickOn(loginButton);
  }

}
