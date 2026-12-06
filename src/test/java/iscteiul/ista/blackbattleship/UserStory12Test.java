package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest12.
 * <p>
 * <b>US12</b> – Como visitante, quero navegar para outros jogos da plataforma, para experimentar outros jogos.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory12}.
 */
public class UserStory12Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory12 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory12(driver);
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
     * Clicar no jogo "Tic Tac Toe" na lista de jogos e verificar
     * que a página do Tic Tac Toe é apresentada.
     */
    @Test
    @DisplayName("US12 - A lista de jogos permite abrir o jogo Tic Tac Toe")
    public void navigateToTicTacToe() {
        page.clickTicTacToe();

        assertEquals("Play Tic Tac Toe Online", page.getGameTitle(),
                "Deve ser apresentada a página do jogo Tic Tac Toe");
        assertTrue(page.getCurrentUrl().contains("/tic-tac-toe"),
                "O URL deve ser o da página do Tic Tac Toe");
    }
}
