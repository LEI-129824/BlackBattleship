package iscteiul.ista.blackbattleship.us129839;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest6.
 * <p>
 * <b>US6</b> – Como jogador, quero que a minha frota seja colocada automaticamente no início da partida,
 * para começar a disparar de imediato.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory6}.
 */
public class UserStory6Test {

    /** Total de casas da frota: navios de 5, 4, 3, 3 e 2 casas. */
    private static final int FLEET_CELLS = 5 + 4 + 3 + 3 + 2;

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory6 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory6(driver);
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
     * Ao iniciar uma partida contra o robot, as duas grelhas são 10x10 e a frota do
     * jogador (17 casas) já está colocada, enquanto a do adversário está escondida.
     */
    @Test
    @DisplayName("US6 - A frota é colocada automaticamente no início da partida")
    public void fleetIsPlacedAutomatically() {
        page.startGameVsRobot("Tester129839");

        assertEquals(100, page.countMyBoardCells(), "A grelha do jogador deve ser 10x10");
        assertEquals(100, page.countOpponentBoardCells(), "A grelha do adversário deve ser 10x10");
        assertEquals(FLEET_CELLS, page.countMyShipCells(),
                "Os cinco navios (5, 4, 3, 3 e 2 casas) devem estar colocados na grelha do jogador");
        assertEquals(0, page.countVisibleOpponentShipCells(),
                "Os navios do adversário não devem estar visíveis");
    }
}
