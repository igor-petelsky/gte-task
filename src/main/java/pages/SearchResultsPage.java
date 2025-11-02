package pages;

import com.codeborne.selenide.*;
import enums.SortType;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchResultsPage {

    private final ElementsCollection catalogProductCards = $$("rz-catalog-goods rz-product-tile");

    private final By itemStatus = By.cssSelector("rz-tile-sell-status");

    private final By itemPrice = By.cssSelector(".price.text-2xl");

    private final SelenideElement sortSelect = $("#sort");

    public ElementsCollection getCatalogProductCards() {
        return catalogProductCards.shouldBe(CollectionCondition.sizeGreaterThan(0));
    }

    public void selectSortAndWaitTextsOfProductCardsChanged(SortType sortType) {
        List<String> before = getCatalogProductCards().texts();
        sortSelect.selectOptionByValue(sortType.getValue());
        sortSelect.shouldHave(Condition.value(sortType.toString().toLowerCase()));

        Selenide.Wait().until(driver -> {
            try {
                List<String> after = getCatalogProductCards().texts();
                return !after.equals(before);
            } catch (org.openqa.selenium.StaleElementReferenceException e) {
                return false;
            }
        });
    }

    public List<SelenideElement> getProductCardsWithAvailableItemsFromCatalog() {
        getCatalogProductCards().last().shouldBe(visible);
        List<SelenideElement> availableItems = new ArrayList<>();

        for (SelenideElement card : catalogProductCards) {
            if (!card.$(itemStatus).exists()) {
                availableItems.add(card);
            }
        }
        return availableItems;
    }

    public List<String> getProductItemPricesFromCatalog() {
        List<String> prices = new ArrayList<>();

        for (SelenideElement card : getProductCardsWithAvailableItemsFromCatalog()) {
            SelenideElement priceEl = card.$(itemPrice);
            if (priceEl.exists()) {
                String cleanPrice = priceEl.getText().replaceAll("[^0-9]", "");
                prices.add(cleanPrice);
            }
        }
        return prices;
    }

    public boolean isProductPricesSortedAscending() {
        List<String> listOfSortedItems = getProductItemPricesFromCatalog();
        List<String> copyOfList = new ArrayList<>(listOfSortedItems);
        Collections.sort(copyOfList);
        return listOfSortedItems.equals(copyOfList);
    }
}
