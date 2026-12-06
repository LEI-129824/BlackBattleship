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
 * Page Object da página do jogo Battleship (papergames.io), usada na US13:
 * "Como visitante, quero aceder à loja (Shop), para ver os itens disponíveis."
 * <p>
 * A classe de testes {@link UserStory13Test} só usa os métodos aqui definidos.
 */
public class UserStory13 {

    /** URL da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Link "Shop" do menu de navegação. */
    @FindBy(css = "a[href='/en/shop']")
    private WebElement shopLink;

    /** Link da categoria "Coins", que só existe na página da loja. */
    @FindBy(css = "a[href='/en/shop/virtual-coins']")
    private WebElement coinsCategoryLink;

    /**
     * Cria o Page Object e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver o WebDriver já iniciado
     */
    public UserStory13(WebDriver driver) {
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

    /** Clica no link "Shop", depois de este estar clicável. */
    public void clickShop() {
        wait.until(ExpectedConditions.elementToBeClickable(shopLink)).click();
    }

    /**
     * Indica se a página da loja mostra as categorias de itens.
     *
     * @return {@code true} se a categoria "Coins" ficou visível
     */
    public boolean isShopCategoriesVisible() {
        return wait.until(ExpectedConditions.visibilityOf(coinsCategoryLink)).isDisplayed();
    }
}
