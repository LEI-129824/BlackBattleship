package iscteiul.ista.blackbattleship.combate129839.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;

/**
 * US15: "Como jogador, quero poder abandonar uma partida, com pedido de confirmação,
 * para não sair por engano."
 */
@Epic("Battleship Online")
@Feature("Abandonar a partida")
public class LeaveGameTest extends BaseTest {

    /** Cancelar na janela de confirmação mantém o jogador na partida. */
    @Test
    @Story("US15 - Abandonar a partida")
    @Description("Clicar em 'Abort game', verificar o pedido de confirmação, cancelar e verificar que a partida continua.")
    public void cancelKeepsPlayerInGame() {
        openHomePage().clickPlayVsRobot()
                .continueToGame(NICKNAME)
                .clickLeaveGame()
                .cancelLeaveGame()
                .shouldStillBePlaying();
    }

    /** Confirmar o abandono termina a partida e volta à página principal. */
    @Test
    @Story("US15 - Abandonar a partida")
    @Description("Clicar em 'Abort game', confirmar e verificar que o jogo volta à página principal.")
    public void confirmReturnsToHomePage() {
        openHomePage().clickPlayVsRobot()
                .continueToGame(NICKNAME)
                .clickLeaveGame()
                .confirmLeaveGame()
                .shouldBeVisible();
        webdriver().shouldHave(url("https://papergames.io/en/battleship"));
    }
}
