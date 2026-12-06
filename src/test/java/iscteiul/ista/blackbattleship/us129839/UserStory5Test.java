package iscteiul.ista.blackbattleship.us129839;

import iscteiul.ista.blackbattleship.BasePage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest5.
 * <p>
 * <b>US5</b> – Como jogador, quero jogar online com um jogador aleatório, para encontrar adversários rapidamente.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory5}.
 */
public class UserStory5Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory5 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory5(driver);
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
     * Clicar em "Play online", indicar o nickname (se for pedido) e verificar que o
     * jogador fica à espera de um adversário aleatório; depois cancelar a procura.
     */
    @Test
    @DisplayName("US5 - Jogar online coloca o jogador à espera de um adversário")
    public void playOnlineWaitsForRandomPlayer() {
        page.clickPlayOnline();
        page.enterNicknameIfAsked("Tester129839");

        assertTrue(page.getFindingPlayerMessage().contains("Finding a random player"),
                "Deve aparecer a mensagem de procura de um jogador aleatório");
        assertTrue(page.getCurrentUrl().contains("/q/"),
                "O URL deve ser o da fila de espera, mas foi: " + page.getCurrentUrl());

        page.cancelSearch();
        assertEquals(BasePage.BATTLESHIP_URL, page.getCurrentUrl(),
                "Depois de cancelar, deve voltar à página principal do jogo");
    }
}
