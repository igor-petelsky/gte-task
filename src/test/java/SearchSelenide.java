import components.SearchBarComponent;
import enums.SortType;
import helpers.SortHelper;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchResultsPage;
import tests_setup_sel.SelenideTestsSetup;

import java.util.List;

public class SearchSelenide extends SelenideTestsSetup {

    private SearchBarComponent searchBarComponent;
    private SearchResultsPage searchResultsPage;

    @BeforeMethod
    public void beforeMethod() {
        searchBarComponent = new SearchBarComponent();
        searchResultsPage = new SearchResultsPage();
    }

    @Test
    public void checkPriceSortAscendingOfCatalogItems() {
        searchBarComponent.searchAndSubmit("samsung s24");
        searchResultsPage.selectSortAndWaitTextsOfProductCardsChanged(SortType.CHEAP);
        List<String> prices = searchResultsPage.getAvailableProductPriceTexts();
        Assert.assertTrue(SortHelper.isSortAscending(prices), "The list of product prices is not sorted by ascending: " +
                prices);
    }
}
