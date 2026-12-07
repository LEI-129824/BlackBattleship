package iscteiul.ista.blackbattleship.combate129839.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object do ecrã de uma partida de Battleship: relógios e pontuações dos jogadores,
 * grelhas, barra de armas, abandono da partida e ecrã final.
 */
public class GamePage {

    /** Casas da grelha do jogador. */
    @FindBy(css = ".current-player table.table-board td")
    private ElementsCollection myCells;

    /** Grelha do adversário quando é a vez do jogador (sem a classe "disable"). */
    @FindBy(css = ".opponent:not(.disable) table.table-board")
    private SelenideElement opponentBoardOnMyTurn;

    /** Casas da grelha do adversário já atingidas (água ou fogo). */
    @FindBy(css = ".opponent table.table-board svg.no-hit, .opponent table.table-board .hit")
    private ElementsCollection opponentMarkedCells;

    /** Relógio do jogador. */
    @FindBy(xpath = "(//div[contains(@class,'players-container')]//app-timer)[1]")
    private SelenideElement myTimer;

    /** Relógio do adversário. */
    @FindBy(xpath = "(//div[contains(@class,'players-container')]//app-timer)[2]")
    private SelenideElement opponentTimer;

    /** Pontuação (partidas ganhas na sala) de cada jogador. */
    @FindBy(css = ".players-container .score")
    private ElementsCollection scores;

    /** Botão "Play again!" mostrado no fim da partida. */
    @FindBy(xpath = "//button[contains(.,'Play again')]")
    private SelenideElement playAgainButton;

    /** Botão "Leave room" mostrado no fim da partida. */
    @FindBy(xpath = "//button[contains(.,'Leave room')]")
    private SelenideElement leaveRoomButton;

    /** Botão do "big missile" na barra de armas. */
    @FindBy(xpath = "//div[@id='player_weapons']//button[.//img[@alt='missile']]")
    private SelenideElement missileButton;

    /** Contador de "big missiles" disponíveis. */
    @FindBy(xpath = "//div[@id='player_weapons']//button[.//img[@alt='missile']]//span[contains(@class,'badge')]")
    private SelenideElement missileCount;

    /** Botões das armas que se ganham com presentes (fragment bomb e nuclear bomb). */
    @FindBy(xpath = "//div[@id='player_weapons']//button[.//img[@alt='fragment-bomb' or @alt='nuclear-bomb']]")
    private ElementsCollection giftWeaponButtons;

    /** Botão para abandonar a partida ("Abort game" antes de jogar, "Resign" depois). */
    @FindBy(xpath = "//button[normalize-space()='Abort game' or normalize-space()='Resign']")
    private SelenideElement leaveGameButton;

    /** Janela de confirmação "Are you sure you want to continue?". */
    @FindBy(css = "mat-dialog-container")
    private SelenideElement confirmDialog;

    /** Botão "Cancel" da janela de confirmação. */
    @FindBy(xpath = "//mat-dialog-container//button[normalize-space()='Cancel']")
    private SelenideElement confirmCancelButton;

    /** Botão vermelho de confirmação ("Abort game" ou "Resign") da janela de confirmação. */
    @FindBy(css = "mat-dialog-container button.btn-danger")
    private SelenideElement confirmLeaveButton;

    /**
     * Espera que seja a vez do jogador disparar (o robot pode começar primeiro).
     *
     * @return esta página
     */
    @Step("Esperar pela vez do jogador")
    public GamePage waitForMyTurn() {
        opponentBoardOnMyTurn.shouldBe(visible, Duration.ofSeconds(30));
        return this;
    }

    /**
     * Dispara sobre uma casa da grelha do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return esta página
     */
    @Step("Disparar sobre a casa ({row}, {column})")
    public GamePage shootAt(int row, int column) {
        opponentCell(row, column).shouldBe(visible).click();
        return this;
    }

    /**
     * Verifica quantos "big missiles" o jogador tem.
     *
     * @param expected número esperado
     * @return esta página
     */
    @Step("Verificar que o jogador tem {expected} big missile(s)")
    public GamePage shouldHaveMissiles(int expected) {
        missileCount.shouldHave(exactText(String.valueOf(expected)));
        return this;
    }

    /**
     * Verifica que as armas dos presentes ainda não estão disponíveis (contador 0 e botão desativado).
     *
     * @return esta página
     */
    @Step("Verificar que as armas dos presentes ainda não estão disponíveis")
    public GamePage shouldHaveGiftWeaponsLocked() {
        giftWeaponButtons.shouldHave(size(2));
        giftWeaponButtons.forEach(b -> b.shouldBe(disabled));
        return this;
    }

    /**
     * Seleciona o "big missile" como arma do próximo disparo.
     *
     * @return esta página
     */
    @Step("Selecionar o big missile")
    public GamePage selectMissile() {
        missileButton.shouldBe(enabled).click();
        missileButton.shouldHave(cssClass("is-selected"));
        return this;
    }

    /**
     * Verifica que o míssil atingiu 5 casas em cruz (a casa escolhida e as quatro à sua volta).
     * As casas à volta só ficam marcadas cerca de 2 segundos depois do disparo; o Selenide espera.
     *
     * @return esta página
     */
    @Step("Verificar que o míssil atingiu 5 casas em cruz")
    public GamePage shouldHaveMissileCrossMarked() {
        opponentMarkedCells.shouldHave(size(5));
        return this;
    }

    /**
     * Clica no botão para abandonar a partida e verifica que é pedida confirmação.
     *
     * @return esta página
     */
    @Step("Clicar em \"Abort game\" e verificar o pedido de confirmação")
    public GamePage clickLeaveGame() {
        leaveGameButton.shouldBe(visible).click();
        confirmDialog.shouldBe(visible).shouldHave(text("Are you sure you want to continue?"));
        return this;
    }

    /**
     * Cancela o abandono da partida na janela de confirmação.
     *
     * @return esta página
     */
    @Step("Cancelar o abandono da partida")
    public GamePage cancelLeaveGame() {
        confirmCancelButton.click();
        confirmDialog.should(disappear);
        return this;
    }

    /**
     * Verifica que a partida continua (a grelha do jogador está visível).
     *
     * @return esta página
     */
    @Step("Verificar que a partida continua")
    public GamePage shouldStillBePlaying() {
        myCells.shouldHave(size(100));
        leaveGameButton.shouldBe(visible);
        return this;
    }

    /**
     * Confirma o abandono da partida.
     *
     * @return a página principal, para onde o jogo volta
     */
    @Step("Confirmar o abandono da partida")
    public HomePage confirmLeaveGame() {
        confirmLeaveButton.click();
        return page(HomePage.class);
    }

    /**
     * Devolve o tempo que resta ao jogador, em segundos.
     *
     * @return segundos restantes
     */
    @Step("Ler o relógio do jogador")
    public int mySecondsLeft() {
        return toSeconds(myTimer.shouldBe(visible).getText());
    }

    /**
     * Devolve o tempo que resta ao adversário, em segundos.
     *
     * @return segundos restantes
     */
    @Step("Ler o relógio do adversário")
    public int opponentSecondsLeft() {
        return toSeconds(opponentTimer.shouldBe(visible).getText());
    }

    /**
     * Espera alguns segundos sem jogar, como um jogador a pensar.
     *
     * @param seconds segundos de espera
     * @return esta página
     */
    @Step("Pensar durante {seconds} segundos sem jogar")
    public GamePage thinkFor(int seconds) {
        sleep(seconds * 1000L);
        return this;
    }

    /**
     * Verifica a soma das pontuações dos dois jogadores.
     *
     * @param expected soma esperada
     * @return esta página
     */
    @Step("Verificar que a soma das pontuações é {expected}")
    public GamePage shouldHaveTotalScore(int expected) {
        scores.shouldHave(size(2));
        int total = scores.asFixedIterable().stream().mapToInt(s -> Integer.parseInt(s.getText().trim())).sum();
        if (total != expected) {
            throw new AssertionError("Soma das pontuações esperada " + expected + ", mas foi " + total);
        }
        return this;
    }

    /**
     * Joga até ao fim: na vez do jogador dispara sobre a próxima casa ainda livre
     * (primeiro em xadrez, depois as restantes) até aparecer o botão "Play again!".
     *
     * @return esta página
     */
    @Step("Jogar até ao fim da partida")
    public GamePage playUntilGameOver() {
        long end = System.currentTimeMillis() + 7 * 60 * 1000;
        int next = 0;
        int[][] order = shootingOrder();
        while (System.currentTimeMillis() < end && !playAgainButton.is(visible)) {
            if (!opponentBoardOnMyTurn.exists()) {
                sleep(300);
                continue;
            }
            while (next < order.length && opponentCell(order[next][0], order[next][1]).$("svg.no-hit, .hit").exists()) {
                next++;
            }
            if (next >= order.length) {
                break;
            }
            SelenideElement cell = opponentCell(order[next][0], order[next][1]);
            if (cell.exists()) {
                executeJavaScript("arguments[0].click();", cell);
            }
            sleep(600);
        }
        return this;
    }

    /**
     * Verifica que a partida terminou e que o ecrã final está visível.
     *
     * @return esta página
     */
    @Step("Verificar o ecrã de fim de partida (\"Play again!\" e \"Leave room\")")
    public GamePage shouldShowGameOver() {
        playAgainButton.shouldBe(visible);
        leaveRoomButton.shouldBe(visible);
        return this;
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
     * Converte um texto "mm:ss" em segundos.
     *
     * @param text texto do relógio
     * @return número de segundos
     */
    private int toSeconds(String text) {
        String[] parts = text.replaceAll("\\s", "").split(":");
        return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
    }

    /**
     * Pausa simples.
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

    /**
     * Casa da grelha do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return o elemento da casa
     */
    private SelenideElement opponentCell(int row, int column) {
        return $(".opponent table.table-board td.cell-" + row + "-" + column);
    }
}
