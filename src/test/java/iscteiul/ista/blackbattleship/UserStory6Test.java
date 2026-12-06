package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes de aceitação da User Story 6 (colocação automática da frota).
 * Usa os métodos do Page Object {@link UserStory6}.
 */
public class UserStory6Test {

    private static final String NICKNAME = "Tomas129831";

    private WebDriver driver;
    private UserStory6 page;

    /** Abre o Chrome, maximiza a janela e abre a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
        page.abrirPagina();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário UserStoryTest6: o jogador inicia um jogo contra o robô e a sua
     * frota completa (17 casas) aparece colocada automaticamente na grelha.
     */
    @Test
    @DisplayName("US6 - A frota completa é colocada automaticamente")
    public void frotaColocadaAutomaticamente() {
        page.recusarCookiesSeAparecer();
        page.clicarPlayVsRobot();
        page.escreverNickname(NICKNAME);
        page.confirmarNickname();

        assertEquals(UserStory6.CASAS_FROTA_COMPLETA, page.contarCasasNavio());
    }
}