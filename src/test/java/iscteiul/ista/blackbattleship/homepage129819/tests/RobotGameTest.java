package iscteiul.ista.blackbattleship.homepage129819.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.homepage129819.pages.BattleshipHomePage;
import org.junit.jupiter.api.Test;

/**
 * US3: "Como jogador, quero jogar contra o robot, para treinar sem precisar de outra pessoa."
 */
@Epic("Battleship Online")
@Feature("Jogar contra o robot")
public class RobotGameTest extends BaseTest {

    /** Ao clicar em "Play vs robot" e indicar um nickname, a partida arranca e o tabuleiro aparece. */
    @Test
    @Story("US3 - Jogar contra o robot")
    @Description("Clicar em 'Play vs robot', indicar um nickname e verificar que o tabuleiro de jogo aparece.")
    public void playVsRobotShowsGameBoard() {
        BattleshipHomePage home = openHomePage();

        home.clickPlayVsRobot();
        home.enterNicknameAndContinue("TesteUS3").shouldShowBoard();
    }
}
