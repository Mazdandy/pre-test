package stockbit.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import stockbit.webdriver.WebDriverInstance;

public class WebDriverHooks {

  @Before
  public void beforeTest() {
    WebDriverInstance.initialize();
  }

  @After
  public void afterTest() {
//    WebDriverInstance.quit();
  }
}
