package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class do cenário de teste UserStoryTest8.
 * <p>
 * <b>US8</b> – Como jogador, quero usar armas especiais e apanhar presentes no tabuleiro,
 * para tornar o jogo mais estratégico.
 */
public class UserStory8 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Barra de armas do jogador. */
    private static final By WEAPONS_BAR = By.id("player_weapons");

    /** Botão do "big missile". */
    private static final By MISSILE_BUTTON = By.xpath("//div[@id='player_weapons']//button[.//img[@alt='missile']]");

    /** Contador de "big missiles" disponíveis. */
    private static final By MISSILE_COUNT =
            By.xpath("//div[@id='player_weapons']//button[.//img[@alt='missile']]//span[contains(@class,'badge')]");

    /** Botões das armas que se ganham com presentes (fragment bomb e nuclear bomb). */
    private static final By GIFT_WEAPON_BUTTONS =
            By.xpath("//div[@id='player_weapons']//button[.//img[@alt='fragment-bomb' or @alt='nuclear-bomb']]");

    /** Grelha do adversário quando é a vez do jogador (sem a classe "disable"). */
    private static final By OPPONENT_READY = By.cssSelector(".opponent:not(.disable) table.table-board");

    /** Casas da grelha do adversário já atingidas (água ou fogo). */
    private static final By OPPONENT_MARKED_CELLS =
            By.cssSelector(".opponent table.table-board svg.no-hit, .opponent table.table-board .hit");

    /**
     * Cria a Page Object da US8.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot e esperar que a barra de armas apareça.
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
        waitVisible(WEAPONS_BAR);
        humanPause();
    }

    /**
     * Devolve o número de "big missiles" disponíveis.
     *
     * @return número de mísseis
     */
    public int getMissileCount() {
        return Integer.parseInt(waitVisible(MISSILE_COUNT).getText().trim());
    }

    /**
     * Indica se as armas dos presentes estão todas desativadas.
     *
     * @return {@code true} se nenhuma arma de presente puder ser usada
     */
    public boolean areGiftWeaponsLocked() {
        return driver.findElements(GIFT_WEAPON_BUTTONS).stream().noneMatch(WebElement::isEnabled);
    }

    /**
     * Devolve o número de armas de presente mostradas na barra.
     *
     * @return número de botões de armas de presente
     */
    public int countGiftWeapons() {
        return driver.findElements(GIFT_WEAPON_BUTTONS).size();
    }

    /**
     * Esperar que seja a vez do jogador disparar (o robot pode começar primeiro).
     */
    public void waitForMyTurn() {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(OPPONENT_READY));
        humanPause();
    }

    /**
     * Selecionar o "big missile" como arma do próximo disparo.
     */
    public void selectMissile() {
        click(MISSILE_BUTTON);
        wait.until(ExpectedConditions.attributeContains(MISSILE_BUTTON, "class", "is-selected"));
    }

    /**
     * Disparar sobre uma casa da grelha do adversário.
     *
     * @param row    linha da casa (0 a 9)
     * @param column coluna da casa (0 a 9)
     */
    public void shootAt(int row, int column) {
        WebElement cell = waitVisible(By.cssSelector(".opponent table.table-board td.cell-" + row + "-" + column));
        try {
            cell.click();
        } catch (ElementClickInterceptedException e) {
            // Uma animação ou anúncio tapa a casa: dispara com um clique por JavaScript.
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell);
        }
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(OPPONENT_MARKED_CELLS, 0));
        humanPause();
    }

    /**
     * Esperar que o míssil rebente (as casas à volta só ficam marcadas cerca de
     * 2 segundos depois do disparo) e devolver o número de casas do adversário atingidas.
     *
     * @return número de casas marcadas com água ou fogo
     */
    public int countCellsHitByMissile() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(OPPONENT_MARKED_CELLS, 1));
        humanPause();
        return driver.findElements(OPPONENT_MARKED_CELLS).size();
    }
}
