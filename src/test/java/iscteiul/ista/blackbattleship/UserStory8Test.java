package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest8.
 * <p>
 * <b>US8</b> – Como jogador, quero usar armas especiais e apanhar presentes no tabuleiro, para tornar o jogo mais estratégico.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory8}.
 */
public class UserStory8Test {

    /** Nickname usado nas partidas. */
    private static final String NICKNAME = "Tester129839";

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory8 page;

    /**
     * Abre o browser, define o tamanho da janela e abre a página principal do jogo.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory8(driver);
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
     * No início da partida o jogador tem 2 big missiles e as armas dos presentes estão bloqueadas.
     */
    @Test
    @DisplayName("US8 - O jogador começa com 2 big missiles")
    public void playerStartsWithTwoMissiles() {
        page.startGameVsRobot(NICKNAME);

        assertEquals(2, page.getMissileCount(), "O jogador deve começar com 2 big missiles");
        assertEquals(2, page.countGiftWeapons(), "Devem existir 2 armas de presente (fragment e nuclear bomb)");
        assertTrue(page.areGiftWeaponsLocked(), "As armas dos presentes devem estar bloqueadas no início");
    }

    /**
     * Disparar um big missile gasta um míssil e atinge 5 casas em cruz de uma só vez.
     */
    @Test
    @DisplayName("US8 - Um big missile atinge várias casas")
    public void missileHitsSeveralCells() {
        page.startGameVsRobot(NICKNAME);
        page.waitForMyTurn();

        page.selectMissile();
        page.shootAt(4, 4);

        assertEquals(1, page.getMissileCount(), "Depois de usar um míssil deve sobrar 1");
        assertEquals(5, page.countCellsHitByMissile(),
                "O míssil deve atingir 5 casas em cruz: a casa (4,4) e as quatro à sua volta");
    }
}
