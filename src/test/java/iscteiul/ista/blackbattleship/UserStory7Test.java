package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da User Story 7 (disparar sobre a grelha do adversário).
 * Usa os métodos do Page Object {@link UserStory7}.
 */
public class UserStory7Test {

    private static final String NICKNAME = "Tomas129831";

    private WebDriver driver;
    private UserStory7 page;

    /** Abre o Chrome, maximiza a janela e abre a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory7(driver);
        page.abrirPagina();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário UserStoryTest7: o jogador inicia um jogo contra o robô, dispara
     * sobre a casa 4-4 da grelha do adversário e essa casa fica marcada.
     */
    @Test
    @DisplayName("US7 - Disparar marca a casa na grelha do adversário")
    public void dispararMarcaCasa() {
        page.recusarCookiesSeAparecer();
        page.clicarPlayVsRobot();
        page.escreverNickname(NICKNAME);
        page.confirmarNickname();
        page.esperarInicioDoJogo();

        page.dispararEm(4, 4);

        assertTrue(page.casaFicouMarcada(4, 4), "A casa 4-4 do adversário não ficou marcada");
    }
}