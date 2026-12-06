package iscteiul.ista.blackbattleship.us129839;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest7.
 * <p>
 * <b>US7</b> – Como jogador, quero disparar sobre a grelha do adversário e ver o resultado,
 * para tentar afundar a sua frota.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory7}.
 */
public class UserStory7Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory7 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory7(driver);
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
     * Numa partida contra o robot, disparar sobre uma casa da grelha do adversário e
     * verificar que essa casa fica marcada como água (miss) ou como acerto (fogo).
     */
    @Test
    @DisplayName("US7 - Disparar marca a casa como água ou acerto")
    public void shootingMarksTheCell() {
        page.startGameVsRobot("Tester129839");
        page.waitForMyTurn();
        assertEquals(0, page.countMarkedOpponentCells(), "No início, nenhuma casa do adversário está marcada");

        page.shootAt(4, 4);

        String result = page.getShotResult(4, 4);
        assertTrue(result.equals("hit") || result.equals("miss"),
                "A casa atingida deve ficar marcada como água ou acerto");
        assertEquals(1, page.countMarkedOpponentCells(), "Só a casa atingida deve estar marcada");
    }
}
