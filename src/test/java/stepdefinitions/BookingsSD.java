package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.SearchResult;

import java.time.Duration;
import java.util.ArrayList;

import static stepdefinitions.SharedSD.getDriver;

public class BookingsSD {

    SearchResult searchResult = new SearchResult();

    @Given("I am on default locations search result screen")
    public void i_am_on_default_locations_search_result_screen() {

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        searchResult.closeDismiss();
    }
    @Then("I verify {string} is within the search result")
    public void i_verify_is_within_the_search_result(String expectedHotel) {


        ArrayList<String> hotelList = searchResult.getHotelList();
        boolean result = false;
        for (String hotel:hotelList)
        {
          //  System.out.println(hotel);
            if(hotel.contains(expectedHotel))
                result = true;
        }

        Assert.assertTrue(result,"Given hotel is not in the list");
    }

    @Then("I verify system displays all hotels within {string} amount")
    public void iVerifySystemDisplaysAllHotelsWithinAmount(String expectedPriceStr) {

        ArrayList<Integer> priceList = searchResult.getPriceList();
        int expectedPrice = Integer.parseInt(expectedPriceStr);
        boolean result = true;

        for (int price : priceList )
        {
           System.out.println(price);
           if(price>expectedPrice)
           {
               result = false;
           }

        }
        Assert.assertTrue(result,"some prices are greater than : "+expectedPriceStr);
    }
}
