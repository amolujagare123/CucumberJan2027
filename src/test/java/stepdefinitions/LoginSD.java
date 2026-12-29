package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginSD {
    WebDriver driver;
    @Given("I open the browser")
    public void i_open_the_browser() {
        driver = new ChromeDriver();

    }
    @Given("I maximize it")
    public void i_maximize_it() {
        driver.manage().window().maximize();
    }

    @Given("I am on login page")
    public void i_am_on_login_page() {

        System.out.println("I am on login page");

        driver.get("https://amolujagare.com/stockmaster/");
    }


    @When("I enter correct username and password")
    public void i_enter_correct_username_and_password() {
        System.out.println("I enter correct username and password");

        driver.findElement(By.name("email")).sendKeys("amolujagare@gmail.com");
        driver.findElement(By.name("password")).sendKeys("admin123");
    }

    @When("I click on login button")
    public void i_click_on_login_button() {
        System.out.println("I click on login button");
        driver.findElement(By.className("btn-login")).click();
    }

    @Then("I should go to dashboard")
    public void i_should_go_to_dashboard() {
        System.out.println("I should go to dashboard");

        Assert.assertEquals(driver.getTitle(),"Dashboard — StockMaster Pro" ,"This is not a dashboard");

    }

    @When("I enter incorrect username and password")
    public void iEnterIncorrectUsernameAndPassword() {
        driver.findElement(By.name("email")).sendKeys("amoluijagare@gmail.com");
        driver.findElement(By.name("password")).sendKeys("admwin123");
    }

    @Then("I should stay on login page")
    public void iShouldStayOnLoginPage() {
        Assert.assertEquals(driver.getTitle(),"StockMaster Pro — Login" ,
                "incorrect or no error message");

    }

    @When("I enter blank username and password")
    public void iEnterBlankUsernameAndPassword() {

        driver.findElement(By.name("email")).sendKeys("");
        driver.findElement(By.name("password")).sendKeys("");
    }

    @When("I enter username as {string} and password as {string}")
    public void iEnterUsernameAsAndPasswordAs(String username, String password) {
        driver.findElement(By.name("email")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
    }
}
