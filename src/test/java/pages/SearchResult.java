package pages;

import org.openqa.selenium.By;

import java.util.AbstractList;
import java.util.ArrayList;

public class SearchResult extends Base {

    By dismiss = By.xpath("//*[contains(@aria-label,'Dismiss ')]");

    public void closeDismiss()
    {
        clickOn(dismiss);
    }

    By hotelListElement = By.xpath("//*[@data-testid='title']");

    public ArrayList<String> getHotelList()
    {
        return getElementTextList(hotelListElement);
    }

    By rawPriceListElement = By.xpath("//*[@data-testid='price-and-discounted-price']");

    public ArrayList<Integer> getPriceList()
    {
        ArrayList<String> priceList = getElementTextList(rawPriceListElement);
        ArrayList<Integer> priceListInt = new ArrayList<>();
        for (String rawPriceStr : priceList )
        {
            String priceStr = rawPriceStr.replaceAll("[^0-9]", "");
            int price = Integer.parseInt(priceStr);
            priceListInt.add(price);
        }
        return priceListInt;
    }
}
