package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US13: aceder à loja (Shop).
 * Usa o Page Object {@link UserStory13}.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 page;

    /** Abre o browser e a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1400, 832));
        page = new UserStory13(driver);
        page.open();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Ao clicar em "Shop", abre-se a loja com as categorias de itens. */
    @Test
    public void shopLinkOpensShopWithCategories() {
        page.clickShop();
        assertTrue(page.isShopCategoriesVisible(), "A loja devia mostrar as categorias de itens");
    }
}
