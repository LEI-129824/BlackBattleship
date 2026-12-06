package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US14: consultar estratégias e FAQ.
 * Usa o Page Object {@link UserStory14}.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 page;

    /** Abre o browser e a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1400, 832));
        page = new UserStory14(driver);
        page.open();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** A página mostra a secção de estratégias. */
    @Test
    public void strategySectionIsVisible() {
        assertTrue(page.isStrategySectionVisible(), "A secção de estratégias devia estar visível");
    }

    /** A página mostra a secção de perguntas frequentes. */
    @Test
    public void faqSectionIsVisible() {
        assertTrue(page.isFaqSectionVisible(), "A secção de FAQ devia estar visível");
    }
}
