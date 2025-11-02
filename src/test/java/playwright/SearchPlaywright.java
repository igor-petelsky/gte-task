package playwright;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import playwright.components.SearchBarComponent;
import playwright.pages.SearchResultsPage;
import playwright.tests_setup_plw.PlaywrightTestsSetup;

public class SearchPlaywright extends PlaywrightTestsSetup {

    private SearchBarComponent searchBarComponent;
    private SearchResultsPage searchResultsPage;

    @BeforeMethod
    public void beforeMethod() {
        searchBarComponent = new SearchBarComponent(page);
        searchResultsPage = new SearchResultsPage(page);
        openMainPage();
    }

    @Test
    public void checkPriceSortAscendingOfCatalogItems() {
        searchBarComponent.searchAndSubmit("iphone 15");
        searchResultsPage.selectSort("cheap");
        Assert.assertTrue(searchResultsPage.isProductPricesSortedAscending(), "The list of product prices is not sorted by ascending: " +
                searchResultsPage.getProductItemPricesFromCatalog());
    }
}
