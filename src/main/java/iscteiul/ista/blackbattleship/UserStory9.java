package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object Class do cenário de teste UserStoryTest9.
 * <p>
 * <b>US9</b> – Como jogador, quero ver o resultado no fim da partida, para saber quem ganhou.
 */
public class UserStory9 extends BasePage {

    /** Tempo máximo de uma partida completa (os dois relógios têm 3 minutos cada). */
    private static final long MAX_GAME_MS = 7 * 60 * 1000;

    /** Botão "Play vs robot" da página principal. */
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//button[contains(.,'Play vs robot')]");

    /** Grelha do adversário quando é a vez do jogador (sem a classe "disable"). */
    private static final By OPPONENT_READY = By.cssSelector(".opponent:not(.disable) table.table-board");

    /** Botão "Play again!" mostrado quando a partida acaba. */
    private static final By PLAY_AGAIN_BUTTON = By.xpath("//button[contains(.,'Play again')]");

    /** Botão "Leave room" mostrado quando a partida acaba. */
    private static final By LEAVE_ROOM_BUTTON = By.xpath("//button[contains(.,'Leave room')]");

    /** Pontuação (partidas ganhas) de cada jogador, na zona dos jogadores. */
    private static final By SCORES = By.cssSelector(".players-container .score");

    /**
     * Cria a Page Object da US9.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory9(WebDriver driver) {
        super(driver);
    }

    /**
     * Iniciar uma partida contra o robot e esperar pela zona dos jogadores.
     *
     * @param nickname nickname a usar na partida
     */
    public void startGameVsRobot(String nickname) {
        click(PLAY_VS_ROBOT_BUTTON);
        enterNicknameIfAsked(nickname);
        waitVisible(SCORES);
        humanPause();
    }

    /**
     * Jogar até ao fim: na vez do jogador dispara sobre a próxima casa ainda livre
     * (primeiro em xadrez, depois as restantes) até aparecer o botão "Play again!".
     */
    public void playUntilGameOver() {
        long end = System.currentTimeMillis() + MAX_GAME_MS;
        int next = 0;
        int[][] order = shootingOrder();
        while (System.currentTimeMillis() < end && !isGameOver()) {
            if (driver.findElements(OPPONENT_READY).isEmpty()) {
                sleep(300);
                continue;
            }
            while (next < order.length && isAlreadyShot(order[next][0], order[next][1])) {
                next++;
            }
            if (next >= order.length) {
                break;
            }
            shoot(order[next][0], order[next][1]);
            sleep(600);
        }
    }

    /**
     * Indica se a partida acabou (botão "Play again!" visível).
     *
     * @return {@code true} se a partida terminou
     */
    public boolean isGameOver() {
        return driver.findElements(PLAY_AGAIN_BUTTON).stream().anyMatch(WebElement::isDisplayed);
    }

    /**
     * Indica se o botão "Leave room" está visível.
     *
     * @return {@code true} se for possível sair da sala
     */
    public boolean isLeaveRoomShown() {
        return driver.findElements(LEAVE_ROOM_BUTTON).stream().anyMatch(WebElement::isDisplayed);
    }

    /**
     * Devolve a soma das pontuações dos dois jogadores (partidas ganhas na sala).
     *
     * @return soma das pontuações
     */
    public int getTotalScore() {
        List<WebElement> scores = driver.findElements(SCORES);
        return scores.stream().mapToInt(s -> Integer.parseInt(s.getText().trim())).sum();
    }

    /**
     * Ordem dos disparos: primeiro as casas em xadrez, depois as restantes.
     *
     * @return lista de pares (linha, coluna)
     */
    private int[][] shootingOrder() {
        int[][] order = new int[100][];
        int i = 0;
        for (int parity = 0; parity < 2; parity++) {
            for (int r = 0; r < 10; r++) {
                for (int c = 0; c < 10; c++) {
                    if ((r + c) % 2 == parity) {
                        order[i++] = new int[]{r, c};
                    }
                }
            }
        }
        return order;
    }

    /**
     * Indica se a casa do adversário já foi atingida.
     *
     * @param row    linha
     * @param column coluna
     * @return {@code true} se a casa já está marcada
     */
    private boolean isAlreadyShot(int row, int column) {
        return !driver.findElements(By.cssSelector(".opponent td.cell-" + row + "-" + column
                + " svg.no-hit, .opponent td.cell-" + row + "-" + column + " .hit")).isEmpty();
    }

    /**
     * Dispara sobre uma casa do adversário (clique por JavaScript, para não ser tapado por animações).
     *
     * @param row    linha
     * @param column coluna
     */
    private void shoot(int row, int column) {
        List<WebElement> cell = driver.findElements(
                By.cssSelector(".opponent table.table-board td.cell-" + row + "-" + column));
        if (!cell.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell.get(0));
        }
    }

    /**
     * Pausa curta entre verificações.
     *
     * @param ms milissegundos
     */
    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
