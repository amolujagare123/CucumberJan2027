package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SharedSD {

    static WebDriver driver;

    @Before ("@booking")
    public void openUrl()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amolujagare.com/practice/cucumber-booking/");
    }

    @After ("@booking")
    public void closeBrowser()
    {
      //  driver.quit();
    }

    public static  WebDriver getDriver() {
        return driver;
    }
}
