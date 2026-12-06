package iscteiul.ista.blackbattleship.us129839;

import iscteiul.ista.blackbattleship.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário de teste UserStoryTest2.
 * <p>
 * <b>US2</b> – Como jogador, quero escolher um nickname, para ser identificado
 * pelos outros jogadores.
 */
public class UserStory2 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Campo do nickname na janela "Who are you?". */
    private static final By NICKNAME_INPUT = By.cssSelector("input[formcontrolname='username']");

    /** Botão "Continue" da janela "Who are you?". */
    private static final By CONTINUE_BUTTON = By.xpath("//mat-dialog-container//button[@type='submit']");

    /** Mensagem de validação mostrada por baixo do campo do nickname. */
    private static final By VALIDATION_MESSAGE = By.cssSelector("mat-dialog-container form p");

    /** Zona do jogo com a informação dos dois jogadores (nome, tempo e pontos). */
    private static final By PLAYERS_INFO = By.cssSelector(".players-container");

    /**
     * Cria a Page Object da US2.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory2(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicar no botão "Play vs robot", o que abre a janela "Who are you?".
     */
    public void clickPlayVsRobot() {
        click(PLAY_VS_ROBOT_BUTTON);
    }

    /**
     * Escrever um nickname no campo da janela "Who are you?" (sem confirmar).
     *
     * @param nickname nickname a escrever
     */
    public void typeNickname(String nickname) {
        waitVisible(NICKNAME_INPUT).sendKeys(nickname);
        humanPause();
    }

    /**
     * Indica se o botão "Continue" está ativo.
     *
     * @return {@code true} se o botão puder ser clicado
     */
    public boolean isContinueEnabled() {
        return waitVisible(CONTINUE_BUTTON).isEnabled();
    }

    /**
     * Devolve a mensagem de validação mostrada por baixo do campo do nickname.
     *
     * @return texto da mensagem
     */
    public String getValidationMessage() {
        return waitVisible(VALIDATION_MESSAGE).getText();
    }

    /**
     * Clicar no botão "Continue" para confirmar o nickname.
     */
    public void clickContinue() {
        click(CONTINUE_BUTTON);
    }

    /**
     * Esperar que a partida arranque e devolver o texto com a informação dos jogadores.
     *
     * @return texto da zona dos jogadores (inclui os nicknames)
     */
    public String getPlayersInfo() {
        return waitVisible(PLAYERS_INFO).getText();
    }
}
