package playwright.components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SearchBarComponent {

    private final Page page;

    private final Locator searchField;
    private final Locator searchSubmitButton;


    public SearchBarComponent(Page page) {
        this.page = page;
        this.searchField = page.locator("//*[@data-testid='search-suggest-input']");
        this.searchSubmitButton = page.locator("//*[@data-testid='search-suggest-submit']");
    }

    public void searchAndSubmit(String item) {
        searchField.fill(item);
        searchSubmitButton.click();
    }
}
