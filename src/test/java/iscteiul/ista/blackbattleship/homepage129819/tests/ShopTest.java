package iscteiul.ista.blackbattleship.homepage129819.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * US13: "Como visitante, quero aceder à loja (Shop), para ver os itens disponíveis."
 */
@Epic("Battleship Online")
@Feature("Loja")
public class ShopTest extends BaseTest {

    /** Ao clicar em "Shop", abre-se a loja com as categorias de itens. */
    @Test
    @Story("US13 - Aceder à loja")
    @Description("Clicar em 'Shop' e verificar que a loja abre e mostra as categorias de itens.")
    public void shopLinkOpensShopWithCategories() {
        openHomePage().clickShop().shouldShowCategories();

        webdriver().shouldHave(urlContaining("/en/shop"));
    }
}
