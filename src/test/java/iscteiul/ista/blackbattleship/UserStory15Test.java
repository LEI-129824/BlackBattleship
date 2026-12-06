package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest15.
 * <p>
 * <b>US15</b> – Como jogador, quero poder abandonar uma partida, com pedido de confirmação, para não sair por engano.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory15}.
 */
public class UserStory15Test {

    /** Nickname usado nas partidas. */
    private static final String NICKNAME = "Tester129839";

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory15 page;

    /**
     * Abre o browser, define o tamanho da janela e abre a página principal do jogo.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory15(driver);
        page.setWindowSize(1552, 832);
        page.open();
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
     * Clicar em "Abort game" pede confirmação; cancelar mantém a partida.
     */
    @Test
    @DisplayName("US15 - Cancelar o abandono mantém a partida")
    public void cancelKeepsPlayerInGame() {
        page.startGameVsRobot(NICKNAME);

        String question = page.clickAbortGame();
        assertTrue(question.contains("Are you sure you want to continue?"),
                "Deve ser pedida confirmação, mas apareceu: " + question);

        page.cancel();
        assertTrue(page.isGameStillRunning(), "Depois de cancelar, a partida deve continuar");
    }

    /**
     * Confirmar o abandono termina a partida e volta à página principal.
     */
    @Test
    @DisplayName("US15 - Confirmar o abandono volta à página principal")
    public void confirmReturnsToHomePage() {
        page.startGameVsRobot(NICKNAME);

        page.clickAbortGame();
        page.confirmAbort();

        assertEquals(BasePage.BATTLESHIP_URL, page.getCurrentUrl(), "Deve voltar à página principal do jogo");
        assertTrue(page.isHomePageShown(), "O botão 'Play vs robot' deve estar visível");
    }
}
