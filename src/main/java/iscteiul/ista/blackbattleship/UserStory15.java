package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class do cenário de teste UserStoryTest15.
 * <p>
 * <b>US15</b> – Como jogador, quero poder abandonar uma partida, com pedido de confirmação,
 * para não sair por engano.
 */
public class UserStory15 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Botão para abandonar a partida ("Abort game" antes de jogar, "Resign" depois). */
    private static final By LEAVE_GAME_BUTTON =
            By.xpath("//button[normalize-space()='Abort game' or normalize-space()='Resign']");

    /** Janela de confirmação. */
    private static final By CONFIRM_DIALOG = By.cssSelector("mat-dialog-container");

    /** Botão "Cancel" da janela de confirmação. */
    private static final By CONFIRM_CANCEL_BUTTON = By.xpath("//mat-dialog-container//button[normalize-space()='Cancel']");

    /** Botão vermelho de confirmação da janela. */
    private static final By CONFIRM_LEAVE_BUTTON = By.cssSelector("mat-dialog-container button.btn-danger");

    /** Grelha do jogador. */
    private static final By MY_BOARD = By.cssSelector(".current-player table.table-board");

    /**
     * Cria a Page Object da US15.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory15(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot e esperar pela grelha do jogador.
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
        waitVisible(MY_BOARD);
        humanPause();
    }

    /**
     * Clicar no botão "Abort game" e devolver a pergunta da janela de confirmação.
     *
     * @return texto da janela de confirmação
     */
    public String clickAbortGame() {
        click(LEAVE_GAME_BUTTON);
        return waitVisible(CONFIRM_DIALOG).getText();
    }

    /**
     * Clicar em "Cancel" na janela de confirmação e esperar que ela feche.
     */
    public void cancel() {
        click(CONFIRM_CANCEL_BUTTON);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CONFIRM_DIALOG));
    }

    /**
     * Confirmar o abandono da partida e esperar pelo regresso à página principal.
     */
    public void confirmAbort() {
        click(CONFIRM_LEAVE_BUTTON);
        wait.until(ExpectedConditions.urlToBe(BATTLESHIP_URL));
    }

    /**
     * Indica se a partida continua a decorrer (grelha do jogador visível).
     *
     * @return {@code true} se a partida continua
     */
    public boolean isGameStillRunning() {
        return driver.findElement(MY_BOARD).isDisplayed();
    }

    /**
     * Indica se a página principal está visível (botão "Play vs robot" à vista).
     *
     * @return {@code true} se está na página principal
     */
    public boolean isHomePageShown() {
        return waitVisible(PLAY_VS_ROBOT_BUTTON).isDisplayed();
    }
}
