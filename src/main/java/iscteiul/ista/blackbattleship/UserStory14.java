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
 * Page Object da página do jogo Battleship (papergames.io), usada na US14:
 * "Como visitante, quero consultar as estratégias e as FAQ, para melhorar o meu jogo."
 * <p>
 * A classe de testes {@link UserStory14Test} só usa os métodos aqui definidos.
 */
public class UserStory14 {

    /** URL da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Título da secção de estratégias. */
    @FindBy(xpath = "//h2[normalize-space()='Battleships strategy: tactics to win']")
    private WebElement strategyHeading;

    /** Título da secção de perguntas frequentes. */
    @FindBy(xpath = "//h2[normalize-space()='Frequently asked questions']")
    private WebElement faqHeading;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver o WebDriver já iniciado
     */
    public UserStory14(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página principal do jogo e recusa o consentimento de cookies, se for pedido. */
    public void open() {
        driver.get(URL);
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions
                    .elementToBeClickable(By.cssSelector("button.fc-cta-do-not-consent"))).click();
            wait.until(ExpectedConditions
                    .invisibilityOfElementLocated(By.cssSelector(".fc-dialog-container")));
        } catch (TimeoutException ignored) {
            // o diálogo de cookies não apareceu: nada a fazer
        }
    }

    /**
     * Indica se a secção de estratégias está visível.
     *
     * @return {@code true} se o título da secção ficou visível
     */
    public boolean isStrategySectionVisible() {
        return wait.until(ExpectedConditions.visibilityOf(strategyHeading)).isDisplayed();
    }

    /**
     * Indica se a secção de perguntas frequentes (FAQ) está visível.
     *
     * @return {@code true} se o título da secção ficou visível
     */
    public boolean isFaqSectionVisible() {
        return wait.until(ExpectedConditions.visibilityOf(faqHeading)).isDisplayed();
    }
}
