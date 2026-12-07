package iscteiul.ista.blackbattleship.combate129839.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.combate129839.pages.GamePage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US16: "Como jogador, quero ver o tempo que me resta e o do adversário,
 * para gerir o tempo das minhas jogadas."
 */
@Epic("Battleship Online")
@Feature("Relógios")
public class TimerTest extends BaseTest {

    /** No início da partida cada jogador tem um relógio perto de 03:00. */
    @Test
    @Story("US16 - Relógio de cada jogador")
    @Description("Começar uma partida contra o robot e verificar que os dois relógios começam perto de 03:00.")
    public void eachPlayerStartsWithThreeMinutes() {
        GamePage game = openHomePage().clickPlayVsRobot().continueToGame(NICKNAME);

        int mine = game.mySecondsLeft();
        int opponent = game.opponentSecondsLeft();
        assertTrue(mine > 150 && mine <= 180, "O relógio do jogador deve começar perto de 03:00, mas mostra " + mine + " s");
        assertTrue(opponent > 150 && opponent <= 180, "O relógio do adversário deve começar perto de 03:00, mas mostra " + opponent + " s");
    }

    /** Na vez do jogador só o seu relógio anda. */
    @Test
    @Story("US16 - Relógio de cada jogador")
    @Description("Esperar pela vez do jogador, não jogar durante 4 segundos e verificar que só o relógio do jogador desce.")
    public void onlyMyClockRunsOnMyTurn() {
        GamePage game = openHomePage().clickPlayVsRobot().continueToGame(NICKNAME).waitForMyTurn();
        int mineBefore = game.mySecondsLeft();
        int opponentBefore = game.opponentSecondsLeft();

        game.thinkFor(4);

        assertTrue(game.mySecondsLeft() < mineBefore, "O relógio do jogador deve descer na sua vez");
        assertEquals(opponentBefore, game.opponentSecondsLeft(), "O relógio do adversário deve ficar parado");
    }
}
