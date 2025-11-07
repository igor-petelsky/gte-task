package playwright;

import helpers.SortHelper;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import playwright.components.SearchBarComponent;
import playwright.pages.SearchResultsPage;
import playwright.tests_setup_plw.PlaywrightTestsSetup;

import java.util.List;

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
        searchBarComponent.searchAndSubmit("samsung s24");
        searchResultsPage.selectSort("cheap");
        List<String> prices = searchResultsPage.getAvailableProductPriceTexts();
        Assert.assertTrue(SortHelper.isSortAscending(prices), "The list of product prices is not sorted by ascending: " +
                prices);
    }
}
