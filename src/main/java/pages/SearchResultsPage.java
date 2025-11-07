package pages;

import com.codeborne.selenide.*;
import enums.SortType;

import java.util.List;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SearchResultsPage {

    private final ElementsCollection catalogProductCards = $$("rz-catalog-goods rz-product-tile");

    private final ElementsCollection availableProductPrices =
            $$("rz-product-tile:has(rz-buy-button) .price.text-2xl, rz-product-tile:has(rz-buy-button) [data-testid='promo-price']");

    public List<String> getAvailableProductPriceTexts() {
        return availableProductPrices.shouldBe(CollectionCondition.sizeGreaterThan(0)).texts();
    }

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
}
