package iscteiul.ista.blackbattleship.combate129839.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

/**
 * US9: "Como jogador, quero ver o resultado no fim da partida, para saber quem ganhou."
 */
@Epic("Battleship Online")
@Feature("Fim da partida")
public class GameResultTest extends BaseTest {

    /** Ao jogar uma partida completa, o vencedor ganha 1 ponto e aparece o ecrã final. */
    @Test
    @Story("US9 - Resultado no fim da partida")
    @Description("Jogar uma partida completa contra o robot e verificar o ecrã final ('Play again!', 'Leave room') e o ponto do vencedor.")
    public void resultIsShownAtTheEnd() {
        openHomePage().clickPlayVsRobot()
                .continueToGame(NICKNAME)
                .shouldHaveTotalScore(0)
                .playUntilGameOver()
                .shouldShowGameOver()
                .shouldHaveTotalScore(1);
    }
}
