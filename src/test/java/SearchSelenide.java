import enums.SortType;
import components.SearchBarComponent;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SearchResultsPage;
import tests_setup_sel.SelenideTestsSetup;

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
        searchBarComponent.searchAndSubmit("iphone 15");
        searchResultsPage.selectSortAndWaitTextsOfProductCardsChanged(SortType.CHEAP);
        Assert.assertTrue(searchResultsPage.isProductPricesSortedAscending(), "The list of product prices is not sorted by ascending: " +
                searchResultsPage.getProductItemPricesFromCatalog());
    }
}
