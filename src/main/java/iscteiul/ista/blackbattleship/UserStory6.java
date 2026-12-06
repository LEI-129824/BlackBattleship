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
 * Page Object da página de Batalha Naval do papergames.io, para o cenário
 * UserStoryTest6: ao iniciar um jogo contra o robô, a frota do jogador é
 * colocada automaticamente na grelha.
 */
public class UserStory6 {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Número de casas ocupadas pela frota completa. */
    public static final int CASAS_FROTA_COMPLETA = 17;

    /** Pausa, em milissegundos, que imita o tempo de reação de um utilizador. */
    private static final long PAUSA_HUMANA_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão que inicia um jogo contra o robô. */
    @FindBy(xpath = "//button[contains(normalize-space(),'Play vs robot')]")
    private WebElement playVsRobotButton;

    /** Campo de texto onde se escreve o nickname. */
    @FindBy(xpath = "//mat-dialog-container//input[@type='text']")
    private WebElement nicknameInput;

    /** Botão "Continue" que confirma o nickname. */
    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private WebElement continueButton;

    /** Localizador do botão "Do not consent" do popup de cookies, que nem sempre aparece. */
    private final By doNotConsentButton = By.cssSelector(".fc-cta-do-not-consent");

    /** Localizador das casas da grelha ocupadas por navios. */
    private final By casasNavio = By.xpath("//*[contains(@class,'ship-cell')]");

    /**
     * Cria o Page Object e inicializa os elementos marcados com {@link FindBy}.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Faz uma pausa curta para a execução se parecer com a de um utilizador real.
     */
    private void pausaHumana() {
        try {
            Thread.sleep(PAUSA_HUMANA_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Abre a página da batalha naval. */
    public void abrirPagina() {
        driver.get(URL);
    }

    /**
     * Recusa os cookies se o popup de consentimento aparecer.
     * Se não aparecer em poucos segundos, o teste continua normalmente.
     */
    public void recusarCookiesSeAparecer() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(doNotConsentButton))
                    .click();
        } catch (TimeoutException e) {
            // O popup não apareceu, não há nada a recusar.
        }
    }

    /** Clica em "Play vs robot". */
    public void clicarPlayVsRobot() {
        pausaHumana();
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Escreve o nickname no campo de registo.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void escreverNickname(String nickname) {
        pausaHumana();
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /** Clica em "Continue" para confirmar o nickname. */
    public void confirmarNickname() {
        pausaHumana();
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /**
     * Espera que a frota completa apareça na grelha e devolve o número de casas
     * ocupadas por navios.
     *
     * @return o número de casas com navio
     */
    public int contarCasasNavio() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(casasNavio));
        try {
            wait.until(ExpectedConditions.numberOfElementsToBe(casasNavio, CASAS_FROTA_COMPLETA));
        } catch (TimeoutException e) {
            // Devolve a contagem real para o assert mostrar o valor encontrado.
        }
        return driver.findElements(casasNavio).size();
    }
}