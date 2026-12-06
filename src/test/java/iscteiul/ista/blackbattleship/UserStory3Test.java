package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da US3: jogar contra o robot.
 * Usa o Page Object {@link UserStory3}.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /** Abre o browser e a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1400, 832));
        page = new UserStory3(driver);
        page.open();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Ao clicar em "Play vs robot" e indicar um nickname, a partida arranca e o tabuleiro aparece. */
    @Test
    public void playVsRobotShowsGameBoard() {
        page.clickPlayVsRobot();
        page.enterNicknameAndContinue("TesteUS3");
        assertTrue(page.isGameBoardVisible(), "O tabuleiro de jogo devia estar visível");
    }
}
