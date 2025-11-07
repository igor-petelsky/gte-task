package playwright.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.List;

public class SearchResultsPage {

    private final Page page;

    private final Locator sortSelect;
    private final Locator availableProductPrices;

    public SearchResultsPage(Page page) {
        this.page = page;
        this.sortSelect = page.locator("#sort");
        this.availableProductPrices = page.locator
                ("rz-product-tile:has(rz-buy-button) .price.text-2xl,rz-product-tile:has(rz-buy-button) [data-testid='promo-price']");
    }

    public List<String> getAvailableProductPriceTexts() {
        return availableProductPrices.allInnerTexts();
    }

    public void selectSort(String sortValue) {
        sortSelect.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        sortSelect.selectOption(sortValue);
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }
}
