package iscteiul.ista.blackbattleship.us129839;

import iscteiul.ista.blackbattleship.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class do cenário de teste UserStoryTest6.
 * <p>
 * <b>US6</b> – Como jogador, quero que a minha frota seja colocada automaticamente
 * no início da partida, para começar a disparar de imediato.
 */
public class UserStory6 extends BasePage {

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Casas da grelha do próprio jogador ("Your boats"). */
    private static final By MY_BOARD_CELLS = By.cssSelector(".current-player table.table-board td");

    /** Casas da grelha do próprio jogador ocupadas por navios. */
    private static final By MY_SHIP_CELLS = By.cssSelector(".current-player table.table-board .ship-cell");

    /** Casas da grelha do adversário. */
    private static final By OPPONENT_BOARD_CELLS = By.cssSelector(".opponent table.table-board td");

    /** Casas da grelha do adversário em que os navios estão visíveis. */
    private static final By OPPONENT_SHIP_CELLS = By.cssSelector(".opponent table.table-board .ship-cell");

    /**
     * Cria a Page Object da US6.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory6(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot: clicar em "Play vs robot", indicar o
     * nickname (se for pedido) e esperar que a grelha do jogador apareça.
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
        waitVisible(MY_BOARD_CELLS);
        humanPause();
    }

    /**
     * Devolve o número de casas da grelha do jogador.
     *
     * @return número de casas (deve ser 100, uma grelha 10x10)
     */
    public int countMyBoardCells() {
        return driver.findElements(MY_BOARD_CELLS).size();
    }

    /**
     * Espera que os navios do jogador apareçam na grelha e devolve o número de casas ocupadas.
     *
     * @return número de casas com navio
     */
    public int countMyShipCells() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(MY_SHIP_CELLS, 0));
        return driver.findElements(MY_SHIP_CELLS).size();
    }

    /**
     * Devolve o número de casas da grelha do adversário.
     *
     * @return número de casas (deve ser 100, uma grelha 10x10)
     */
    public int countOpponentBoardCells() {
        return driver.findElements(OPPONENT_BOARD_CELLS).size();
    }

    /**
     * Devolve o número de navios do adversário visíveis na sua grelha.
     *
     * @return número de casas com navio visíveis (deve ser 0 no início)
     */
    public int countVisibleOpponentShipCells() {
        return driver.findElements(OPPONENT_SHIP_CELLS).size();
    }
}
