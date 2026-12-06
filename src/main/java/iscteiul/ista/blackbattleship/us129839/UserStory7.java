package iscteiul.ista.blackbattleship.us129839;

import iscteiul.ista.blackbattleship.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class do cenário de teste UserStoryTest7.
 * <p>
 * <b>US7</b> – Como jogador, quero disparar sobre a grelha do adversário e ver o
 * resultado, para tentar afundar a sua frota.
 */
public class UserStory7 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Zona da grelha do adversário quando é a vez do jogador (sem a classe "disable"). */
    private static final By OPPONENT_READY = By.cssSelector(".opponent:not(.disable) table.table-board");

    /** Casas da grelha do adversário já atingidas (água ou fogo). */
    private static final By OPPONENT_MARKED_CELLS =
            By.cssSelector(".opponent table.table-board svg.no-hit, .opponent table.table-board .hit");

    /**
     * Cria a Page Object da US7.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory7(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot: clicar em "Play vs robot" e indicar o
     * nickname (se for pedido).
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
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
     * Disparar sobre uma casa da grelha do adversário.
     *
     * @param row    linha da casa (0 a 9)
     * @param column coluna da casa (0 a 9)
     */
    public void shootAt(int row, int column) {
        WebElement cell = waitVisible(opponentCell(row, column));
        try {
            cell.click();
        } catch (ElementClickInterceptedException e) {
            // Uma animação ou anúncio tapa a casa: dispara com um clique por JavaScript.
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell);
        }
        humanPause();
    }

    /**
     * Esperar que a casa indicada fique marcada e devolver o resultado do tiro.
     *
     * @param row    linha da casa (0 a 9)
     * @param column coluna da casa (0 a 9)
     * @return "hit" se acertou num navio (fogo) ou "miss" se acertou na água
     */
    public String getShotResult(int row, int column) {
        By hit = By.cssSelector(".opponent td.cell-" + row + "-" + column + " .hit");
        By miss = By.cssSelector(".opponent td.cell-" + row + "-" + column + " svg.no-hit");
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(hit),
                ExpectedConditions.presenceOfElementLocated(miss)));
        return driver.findElements(hit).isEmpty() ? "miss" : "hit";
    }

    /**
     * Devolve o número de casas da grelha do adversário já atingidas.
     *
     * @return número de casas marcadas com água ou fogo
     */
    public int countMarkedOpponentCells() {
        return driver.findElements(OPPONENT_MARKED_CELLS).size();
    }

    /**
     * Localizador de uma casa da grelha do adversário.
     *
     * @param row    linha da casa (0 a 9)
     * @param column coluna da casa (0 a 9)
     * @return localizador CSS da casa
     */
    private By opponentCell(int row, int column) {
        return By.cssSelector(".opponent table.table-board td.cell-" + row + "-" + column);
    }
}
