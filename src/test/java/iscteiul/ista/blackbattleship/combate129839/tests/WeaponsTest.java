package iscteiul.ista.blackbattleship.combate129839.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

/**
 * US8: "Como jogador, quero usar armas especiais e apanhar presentes no tabuleiro,
 * para tornar o jogo mais estratégico."
 */
@Epic("Battleship Online")
@Feature("Armas especiais")
public class WeaponsTest extends BaseTest {

    /** O jogador começa com 2 big missiles e as armas dos presentes bloqueadas. */
    @Test
    @Story("US8 - Usar armas especiais")
    @Description("Começar uma partida contra o robot e verificar que há 2 big missiles e que as armas dos presentes estão bloqueadas.")
    public void playerStartsWithTwoMissiles() {
        openHomePage().clickPlayVsRobot()
                .continueToGame(NICKNAME)
                .shouldHaveMissiles(2)
                .shouldHaveGiftWeaponsLocked();
    }

    /** Disparar um big missile gasta um míssil e atinge várias casas de uma vez. */
    @Test
    @Story("US8 - Usar armas especiais")
    @Description("Selecionar o big missile, disparar na casa (4,4) e verificar que fica 1 míssil e várias casas atingidas.")
    public void missileHitsSeveralCells() {
        openHomePage().clickPlayVsRobot()
                .continueToGame(NICKNAME)
                .waitForMyTurn()
                .selectMissile()
                .shootAt(4, 4)
                .shouldHaveMissiles(1)
                .shouldHaveSeveralMarkedOpponentCells();
    }
}
