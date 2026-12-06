package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base das Page Object Classes do jogo Battleship (papergames.io).
 * <p>
 * Reúne as operações comuns a todos os cenários de teste: abrir a página
 * principal do jogo, definir o tamanho da janela, aceitar o aviso de cookies
 * (se aparecer) e fazer pausas que simulam o ritmo de um utilizador humano.
 */
public abstract class BasePage {

    /** URL da página principal do jogo Battleship. */
    public static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera explícita por um elemento da página. */
    protected static final Duration TIMEOUT = Duration.ofSeconds(15);

    /** Pausa entre ações, para a execução ser parecida com a de um humano. */
    private static final long HUMAN_PAUSE_MS = 1000;

    /** Botão de aceitação do aviso de consentimento de cookies (se existir). */
    private static final By COOKIE_CONSENT_BUTTON = By.cssSelector("button.fc-cta-consent");

    /** Campo do nickname na janela "Who are you?". */
    private static final By NICKNAME_INPUT = By.cssSelector("input[placeholder='Nickname']");

    /** Botão "Continue" da janela "Who are you?". */
    private static final By NICKNAME_CONTINUE_BUTTON = By.xpath("//button[contains(.,'Continue')]");

    /** WebDriver que controla o browser. */
    protected final WebDriver driver;

    /** Espera explícita usada para aguardar pelos elementos da página. */
    protected final WebDriverWait wait;

    /**
     * Cria a página associada ao WebDriver indicado.
     *
     * @param driver WebDriver que controla o browser
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Abrir a página principal do jogo Battleship e aceitar os cookies, se for pedido.
     */
    public void open() {
        driver.get(BATTLESHIP_URL);
        acceptCookiesIfPresent();
        humanPause();
    }

    /**
     * Definir o tamanho da janela do browser.
     *
     * @param width  largura da janela, em píxeis
     * @param height altura da janela, em píxeis
     */
    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    /**
     * Devolve o URL da página atualmente aberta no browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Aceita o aviso de consentimento de cookies, caso apareça em até 5 segundos.
     * Se o aviso não aparecer, não faz nada.
     */
    protected void acceptCookiesIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON))
                    .click();
        } catch (TimeoutException e) {
            // O aviso de cookies não apareceu: segue o teste.
        }
    }

    /**
     * Escrever o nickname e confirmar, caso o site mostre a janela "Who are you?"
     * (acontece quando o browser não tem sessão iniciada). Se a janela não aparecer
     * em até 5 segundos, não faz nada.
     *
     * @param nickname nickname a usar no jogo
     */
    public void enterNicknameIfAsked(String nickname) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT))
                    .sendKeys(nickname);
            humanPause();
            click(NICKNAME_CONTINUE_BUTTON);
        } catch (TimeoutException e) {
            // A janela do nickname não apareceu: o utilizador já está identificado.
        }
    }

    /**
     * Espera até o elemento estar visível e devolve-o.
     *
     * @param locator localizador CSS ou XPath do elemento
     * @return o elemento visível
     */
    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Espera até o elemento estar clicável e clica nele.
     *
     * @param locator localizador CSS ou XPath do elemento
     */
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        humanPause();
    }

    /**
     * Pausa curta que simula o tempo de reação de um utilizador humano.
     */
    protected void humanPause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
