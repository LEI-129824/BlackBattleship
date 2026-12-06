package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da página do jogo Battleship (papergames.io), usada na US3:
 * "Como jogador, quero jogar contra o robot, para treinar sem precisar de outra pessoa."
 * <p>
 * Esta classe concentra os localizadores e as operações sobre a página.
 * A classe de testes {@link UserStory3Test} só usa os métodos aqui definidos.
 */
public class UserStory3 {

    /** URL da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private static final By COOKIES_DECLINE = By.cssSelector("button.fc-cta-do-not-consent");
    private static final By COOKIES_DIALOG = By.cssSelector(".fc-dialog-container");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[.//*[normalize-space()='Play vs robot']]")
    private WebElement playVsRobotButton;

    /** Campo de nickname do diálogo "Who are you?". */
    @FindBy(css = "input[formcontrolname='username']")
    private WebElement nicknameInput;

    /** Botão "Continue" do diálogo do nickname (só fica ativo com um nickname válido). */
    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Continue']")
    private WebElement continueButton;

    /** Zona do tabuleiro de jogo, que só aparece quando a partida arranca. */
    @FindBy(css = ".scrollable-flex")
    private WebElement gameBoard;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver o WebDriver já iniciado
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página principal do jogo e recusa o consentimento de cookies, se for pedido. */
    public void open() {
        driver.get(URL);
        declineCookiesIfPresent();
    }

    /** Recusa o diálogo de consentimento de cookies, caso apareça. */
    private void declineCookiesIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(COOKIES_DECLINE)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(COOKIES_DIALOG));
        } catch (TimeoutException ignored) {
            // o diálogo não apareceu: nada a fazer
        }
    }

    /** Clica no botão "Play vs robot", depois de este estar clicável. */
    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Preenche o nickname no diálogo "Who are you?" e confirma.
     *
     * @param nickname o nickname a usar na partida
     */
    public void enterNicknameAndContinue(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput)).sendKeys(nickname);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Espera que o tabuleiro apareça e indica se está visível.
     *
     * @return {@code true} se o tabuleiro de jogo ficou visível
     */
    public boolean isGameBoardVisible() {
        return wait.until(ExpectedConditions.visibilityOf(gameBoard)).isDisplayed();
    }
}
