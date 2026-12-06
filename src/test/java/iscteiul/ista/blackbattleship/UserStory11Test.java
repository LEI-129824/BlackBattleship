package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US11: ver o leaderboard diário.
 * Usa o Page Object {@link UserStory11}.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    /** Abre o browser e a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1400, 832));
        page = new UserStory11(driver);
        page.open();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** O leaderboard diário aparece na página principal. */
    @Test
    public void dailyLeaderboardIsVisible() {
        assertTrue(page.isLeaderboardVisible(), "O leaderboard diário devia estar visível");
    }

    /** O leaderboard lista pelo menos um jogador. */
    @Test
    public void dailyLeaderboardListsPlayers() {
        assertTrue(page.getLeaderboardPlayerCount() > 0, "O leaderboard devia listar jogadores");
    }
}
