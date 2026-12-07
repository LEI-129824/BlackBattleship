package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest16.
 * <p>
 * <b>US16</b> – Como jogador, quero ver o tempo que me resta e o do adversário, para gerir o tempo das minhas jogadas.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory16}.
 */
public class UserStory16Test {

    /** Nickname usado nas partidas. */
    private static final String NICKNAME = "Tester129839";

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory16 page;

    /**
     * Abre o browser, define o tamanho da janela e abre a página principal do jogo.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory16(driver);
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
     * No início da partida cada jogador tem no máximo 3 minutos.
     */
    @Test
    @DisplayName("US16 - Cada jogador começa com 3 minutos")
    public void eachPlayerStartsWithThreeMinutes() {
        page.startGameVsRobot(NICKNAME);

        int mine = page.getMySecondsLeft();
        int opponent = page.getOpponentSecondsLeft();
        assertTrue(mine > 150 && mine <= 180, "O relógio do jogador deve começar perto de 03:00, mas mostra " + mine + " s");
        assertTrue(opponent > 150 && opponent <= 180,
                "O relógio do adversário deve começar perto de 03:00, mas mostra " + opponent + " s");
    }

    /**
     * Na vez do jogador só o seu relógio anda; o do adversário fica parado.
     */
    @Test
    @DisplayName("US16 - Na minha vez só o meu relógio anda")
    public void onlyMyClockRunsOnMyTurn() {
        page.startGameVsRobot(NICKNAME);
        page.waitForMyTurn();
        int mineBefore = page.getMySecondsLeft();
        int opponentBefore = page.getOpponentSecondsLeft();

        page.thinkFor(4);

        assertTrue(page.getMySecondsLeft() < mineBefore, "O relógio do jogador deve descer na sua vez");
        assertEquals(opponentBefore, page.getOpponentSecondsLeft(), "O relógio do adversário deve ficar parado");
    }
}
