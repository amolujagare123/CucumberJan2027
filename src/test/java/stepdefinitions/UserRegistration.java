package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UserRegistration {

WebDriver driver ;
    @Given("I am on user registration page")
    public void i_am_on_user_registration_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amolujagare.com/practice/5fileds.html");
    }
    @When("I enter below details")
    public void i_enter_below_details(DataTable dataTable) {
        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
        // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
        // Double, Byte, Short, Long, BigInteger or BigDecimal.
        //


        List<List<String>> data = dataTable.asLists();

        driver.findElement(By.id("name")).sendKeys(data.get(0).get(0));
        driver.findElement(By.id("email")).sendKeys(data.get(0).get(1));
        driver.findElement(By.id("contact")).sendKeys(data.get(0).get(2));
        driver.findElement(By.id("city")).sendKeys(data.get(0).get(3));
        driver.findElement(By.id("address")).sendKeys(data.get(0).get(4));


    }
    @When("I click on submit button")
    public void i_click_on_submit_button() {

    }
    @Then("I user should be submitted")
    public void i_user_should_be_submitted() {


    }

}
