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
import java.util.List;

/**
 * Page Object da página do jogo Battleship (papergames.io), usada na US11:
 * "Como visitante, quero ver a classificação diária (daily leaderboard),
 * para comparar o meu desempenho com o dos outros."
 * <p>
 * A classe de testes {@link UserStory11Test} só usa os métodos aqui definidos.
 */
public class UserStory11 {

    /** URL da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Texto do título do leaderboard diário (inclui a contagem decrescente). */
    @FindBy(xpath = "//span[starts-with(normalize-space(),'Daily leaderboard')]")
    private WebElement leaderboardTitle;

    /** Avatares dos jogadores listados na tabela do leaderboard (um por linha). */
    @FindBy(xpath = "//table//img[@alt='avatar image']")
    private List<WebElement> leaderboardPlayers;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver o WebDriver já iniciado
     */
    public UserStory11(WebDriver driver) {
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
     * Indica se o título do leaderboard diário está visível.
     *
     * @return {@code true} se o título ficou visível
     */
    public boolean isLeaderboardVisible() {
        return wait.until(ExpectedConditions.visibilityOf(leaderboardTitle)).isDisplayed();
    }

    /**
     * Conta os jogadores apresentados no leaderboard.
     *
     * @return o número de jogadores listados
     */
    public int getLeaderboardPlayerCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(leaderboardPlayers));
        return leaderboardPlayers.size();
    }
}
