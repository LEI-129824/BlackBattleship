package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class do cenário de teste UserStoryTest16.
 * <p>
 * <b>US16</b> – Como jogador, quero ver o tempo que me resta e o do adversário,
 * para gerir o tempo das minhas jogadas.
 */
public class UserStory16 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Relógios dos dois jogadores (o primeiro é o do jogador, o segundo o do adversário). */
    private static final By TIMERS = By.cssSelector(".players-container app-timer");

    /** Relógio do jogador. */
    private static final By MY_TIMER = By.xpath("(//div[contains(@class,'players-container')]//app-timer)[1]");

    /** Relógio do adversário. */
    private static final By OPPONENT_TIMER = By.xpath("(//div[contains(@class,'players-container')]//app-timer)[2]");

    /** Grelha do adversário quando é a vez do jogador (sem a classe "disable"). */
    private static final By OPPONENT_READY = By.cssSelector(".opponent:not(.disable) table.table-board");

    /**
     * Cria a Page Object da US16.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory16(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot e esperar pelos relógios.
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
        wait.until(ExpectedConditions.numberOfElementsToBe(TIMERS, 2));
    }

    /**
     * Esperar que seja a vez do jogador (o robot pode começar primeiro).
     */
    public void waitForMyTurn() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(OPPONENT_READY));
    }

    /**
     * Devolve o tempo que resta ao jogador, em segundos.
     *
     * @return segundos restantes
     */
    public int getMySecondsLeft() {
        return toSeconds(waitVisible(MY_TIMER).getText());
    }

    /**
     * Devolve o tempo que resta ao adversário, em segundos.
     *
     * @return segundos restantes
     */
    public int getOpponentSecondsLeft() {
        return toSeconds(waitVisible(OPPONENT_TIMER).getText());
    }

    /**
     * Esperar o número de segundos indicado sem jogar (como um jogador a pensar).
     *
     * @param seconds segundos de espera
     */
    public void thinkFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Converte um texto "mm:ss" em segundos.
     *
     * @param text texto do relógio
     * @return número de segundos
     */
    private int toSeconds(String text) {
        String[] parts = text.replaceAll("\\s", "").split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }
}
