package stepdefinitions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Usersubscription {
    WebDriver driver;

    @Given("I am on user subscription page")
    public void i_am_on_user_subscription_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amolujagare.com/practice/4fields.html");
    }

    @When("I enter {} , {} , {} , {}")
    public void i_enter(String name, String email, String contact, String city) throws InterruptedException {
        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("contact")).sendKeys(contact);
        driver.findElement(By.id("city")).sendKeys(city);
        Thread.sleep(4000);
    }

    @When("I click on subscribe button")
    public void i_click_on_subscribe_button() {

    }

    @Then("I user should be subscribed")
    public void i_user_should_be_subscribed() {

    }
}
