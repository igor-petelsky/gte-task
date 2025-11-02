package playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SearchResultsPage {

    private final Page page;

    private final Locator catalogProductCards;
    private final Locator sortSelect;
    private final Locator itemStatus;
    private final Locator itemPrice;

    public SearchResultsPage(Page page) {
        this.page = page;
        this.catalogProductCards = page.locator("rz-catalog-goods rz-product-tile");
        this.sortSelect = page.locator("#sort");
        this.itemStatus = page.locator("rz-tile-sell-status");
        this.itemPrice = page.locator(".price.text-2xl");
    }

    public void selectSort(String sortValue) {
        sortSelect.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        sortSelect.selectOption(sortValue);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public List<Locator> getProductCardsWithAvailableItemsFromCatalog() {
        catalogProductCards.last().waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        List<Locator> availableItems = new ArrayList<>();
        int count = catalogProductCards.count();
        for (int i = 0; i < count; i++) {
            Locator card = catalogProductCards.nth(i);
            if (!card.locator(itemStatus).isVisible()) {
                availableItems.add(card);
            }
        }
        return availableItems;
    }

    public List<String> getProductItemPricesFromCatalog() {
        List<String> prices = new ArrayList<>();
        List<Locator> availableCards = getProductCardsWithAvailableItemsFromCatalog();

        for (Locator card : availableCards) {
            Locator priceEl = card.locator(itemPrice);
            if (priceEl.isVisible()) {
                String cleanPrice = priceEl.innerText().replaceAll("[^0-9]", "");
                prices.add(cleanPrice);
            }
        }

        return prices;
    }

    public boolean isProductPricesSortedAscending() {
        List<String> prices = getProductItemPricesFromCatalog();
        List<String> sorted = new ArrayList<>(prices);
        Collections.sort(sorted);
        return prices.equals(sorted);
    }
}
