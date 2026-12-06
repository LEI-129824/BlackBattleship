package iscteiul.ista.blackbattleship.homepage129819.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.homepage129819.pages.BattleshipHomePage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * US11: "Como visitante, quero ver a classificação diária (daily leaderboard),
 * para comparar o meu desempenho com o dos outros."
 */
@Epic("Battleship Online")
@Feature("Classificação diária")
public class LeaderboardTest extends BaseTest {

    /** O leaderboard diário aparece na página principal. */
    @Test
    @Story("US11 - Ver o leaderboard diário")
    @Description("Abrir a página principal e verificar que o leaderboard diário está visível.")
    public void dailyLeaderboardIsVisible() {
        openHomePage().shouldShowDailyLeaderboard();
    }

    /** O leaderboard lista pelo menos um jogador. */
    @Test
    @Story("US11 - Ver o leaderboard diário")
    @Description("Abrir a página principal e verificar que o leaderboard lista jogadores.")
    public void dailyLeaderboardListsPlayers() {
        BattleshipHomePage home = openHomePage();

        assertTrue(home.leaderboardPlayerCount() > 0, "O leaderboard devia listar jogadores");
    }
}
