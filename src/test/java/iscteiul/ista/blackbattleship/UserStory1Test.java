package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest1.
 * <p>
 * <b>US1</b> – Como visitante, quero ver as regras do jogo na página principal, para saber como se joga antes de começar.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory1}.
 */
public class UserStory1Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory1 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory1(driver);
        page.open();
        page.setWindowSize(996, 537);
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Verificar que as regras mostram a grelha 10x10 e os cinco navios (5, 4, 3, 3 e 2 casas),
     * que os jogadores disparam à vez e que quem acerta num navio volta a disparar.
     */
    @Test
    @DisplayName("US1 - As regras do jogo são apresentadas na página principal")
    public void rulesAreShown() {
        String rules = page.getRulesText();

        assertTrue(rules.contains("10x10 grid"), "As regras devem indicar a grelha 10x10");
        assertTrue(rules.contains("five ships, of 5, 4, 3, 3 and 2 squares"),
                "As regras devem indicar os cinco navios (5, 4, 3, 3 e 2 casas)");
        assertTrue(rules.contains("take turns"), "As regras devem indicar que se dispara à vez");
        assertTrue(rules.contains("they can fire again"),
                "As regras devem indicar que quem acerta volta a disparar");
    }
}
