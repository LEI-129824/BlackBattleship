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
 * UserStoryTest5: o jogador escolhe jogar online e o site começa a procurar
 * um adversário aleatório.
 * <p>
 * No fim do cenário, a procura é sempre cancelada, para o teste não acabar
 * emparelhado com um jogador real.
 */
public class UserStory5 {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa, em milissegundos, que imita o tempo de reação de um utilizador. */
    private static final long PAUSA_HUMANA_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play online", que procura um adversário aleatório. */
    @FindBy(xpath = "//button[contains(normalize-space(),'Play online')]")
    private WebElement playOnlineButton;

    /** Campo de texto onde se escreve o nickname. */
    @FindBy(xpath = "//mat-dialog-container//input[@type='text']")
    private WebElement nicknameInput;

    /** Botão "Continue" que confirma o nickname. */
    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private WebElement continueButton;

    /** Localizador do botão "Do not consent" do popup de cookies, que nem sempre aparece. */
    private final By doNotConsentButton = By.cssSelector(".fc-cta-do-not-consent");

    /** Localizador do botão "Cancel", que só aparece enquanto se procura adversário. */
    private final By cancelButton = By.xpath("//button[normalize-space()='Cancel']");

    /**
     * Cria o Page Object e inicializa os elementos marcados com {@link FindBy}.
     *
     * @param driver o WebDriver usado no teste
     */
    public UserStory5(WebDriver driver) {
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

    /** Clica em "Play online". */
    public void clicarPlayOnline() {
        pausaHumana();
        wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton)).click();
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
     * Espera que apareça o botão "Cancel", sinal de que se está à procura de adversário.
     *
     * @return o texto do botão de cancelar
     */
    public String obterTextoBotaoCancelar() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cancelButton)).getText().trim();
    }

    /**
     * Cancela a procura de adversário e espera que o botão "Cancel" desapareça.
     *
     * @return {@code true} se a procura foi cancelada
     */
    public boolean cancelarProcura() {
        pausaHumana();
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(cancelButton));
    }
}