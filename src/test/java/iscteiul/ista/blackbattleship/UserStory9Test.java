package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest9.
 * <p>
 * <b>US9</b> – Como jogador, quero ver o resultado no fim da partida, para saber quem ganhou.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory9}.
 */
public class UserStory9Test {

    /** Nickname usado nas partidas. */
    private static final String NICKNAME = "Tester129839";

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory9 page;

    /**
     * Abre o browser, define o tamanho da janela e abre a página principal do jogo.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory9(driver);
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
     * Jogar uma partida completa contra o robot e verificar que, no fim, o jogo mostra
     * o resultado: o vencedor ganha 1 ponto e aparecem os botões "Play again!" e "Leave room".
     */
    @Test
    @DisplayName("US9 - No fim da partida é mostrado o resultado")
    public void resultIsShownAtTheEnd() {
        page.startGameVsRobot(NICKNAME);
        assertEquals(0, page.getTotalScore(), "No início ninguém tem pontos");

        page.playUntilGameOver();

        assertTrue(page.isGameOver(), "A partida deve terminar e mostrar o botão 'Play again!'");
        assertTrue(page.isLeaveRoomShown(), "Deve ser possível sair da sala ('Leave room')");
        assertEquals(1, page.getTotalScore(), "O vencedor deve ganhar 1 ponto");
    }
}
