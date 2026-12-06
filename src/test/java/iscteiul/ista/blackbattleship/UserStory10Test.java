package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest10.
 * <p>
 * <b>US10</b> – Como organizador, quero criar um torneio, para organizar um campeonato entre vários jogadores.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory10}.
 */
public class UserStory10Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory10 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory10(driver);
        page.open();
        page.setWindowSize(1552, 832);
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
     * Clicar no botão "Create tournament" e verificar que é apresentada
     * a página de criação de torneio ("Tournament creation").
     */
    @Test
    @DisplayName("US10 - O botão Create tournament abre a página de criação de torneio")
    public void createTournamentOpensCreationPage() {
        page.clickCreateTournament();

        assertEquals("Tournament creation", page.getPageTitle(),
                "Deve ser apresentada a página de criação de torneio");
        assertTrue(page.getCurrentUrl().contains("create-tournament"),
                "O URL deve ser o da página de criação de torneio");
    }
}
