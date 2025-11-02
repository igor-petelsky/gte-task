package components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class SearchBarComponent {

    private final SelenideElement searchField = $x("//*[@data-testid='search-suggest-input']");
    private final SelenideElement searchSubmitButton = $x("//*[@data-testid='search-suggest-submit']");

    public void searchAndSubmit(String item) {
        searchField.shouldBe(visible).sendKeys(item);
        searchSubmitButton.click();
    }
}
