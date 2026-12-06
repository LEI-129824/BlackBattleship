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
 * UserStoryTest7: o jogador dispara sobre uma casa da grelha do adversário
 * e essa casa fica marcada.
 */
public class UserStory7 {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa, em milissegundos, que imita o tempo de reação de um utilizador. */
    private static final long PAUSA_HUMANA_MS = 1000;

    /** Tempo, em milissegundos, para o jogo arrancar depois de confirmar o nickname. */
    private static final long ESPERA_INICIO_JOGO_MS = 3000;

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

    /**
     * Cria o Page Object e inicializa os elementos marcados com {@link FindBy}.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Faz uma pausa com a duração indicada.
     *
     * @param millis duração da pausa em milissegundos
     */
    private void pausa(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Devolve o localizador de uma casa da grelha do adversário (a segunda tabela).
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     * @return o localizador da casa
     */
    private By casaAdversario(int linha, int coluna) {
        return By.xpath("(//table[contains(@class,'table-board')])[2]"
                + "//td[contains(@class,'cell-" + linha + "-" + coluna + "')]");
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
        pausa(PAUSA_HUMANA_MS);
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * Escreve o nickname no campo de registo.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void escreverNickname(String nickname) {
        pausa(PAUSA_HUMANA_MS);
        wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        nicknameInput.clear();
        nicknameInput.sendKeys(nickname);
    }

    /** Clica em "Continue" para confirmar o nickname. */
    public void confirmarNickname() {
        pausa(PAUSA_HUMANA_MS);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    /** Espera que o jogo comece, como o "pause 3000" da gravação. */
    public void esperarInicioDoJogo() {
        pausa(ESPERA_INICIO_JOGO_MS);
    }

    /**
     * Dispara sobre uma casa da grelha do adversário.
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     */
    public void dispararEm(int linha, int coluna) {
        wait.until(ExpectedConditions.elementToBeClickable(casaAdversario(linha, coluna))).click();
    }

    /**
     * Verifica se a casa da grelha do adversário ficou marcada depois do disparo.
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     * @return {@code true} se a casa ficou marcada; {@code false} se a marca não aparecer em 10 segundos
     */
    public boolean casaFicouMarcada(int linha, int coluna) {
        By marca = By.xpath("(//table[contains(@class,'table-board')])[2]"
                + "//td[contains(@class,'cell-" + linha + "-" + coluna + "')]"
                + "//*[contains(@class,'hit')]");
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(marca));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}