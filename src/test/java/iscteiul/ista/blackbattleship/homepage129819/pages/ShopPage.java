package iscteiul.ista.blackbattleship.homepage129819.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da loja (Shop) do papergames.io (https://papergames.io/en/shop).
 */
public class ShopPage {

    /** Link da categoria "Coins", que só existe na página da loja. */
    @FindBy(css = "a[href='/en/shop/virtual-coins']")
    private SelenideElement coinsCategory;

    /**
     * Verifica que a loja mostra as categorias de itens.
     *
     * @return esta página
     */
    @Step("Verificar que a loja mostra as categorias de itens")
    public ShopPage shouldShowCategories() {
        coinsCategory.shouldBe(visible);
        return this;
    }
}
