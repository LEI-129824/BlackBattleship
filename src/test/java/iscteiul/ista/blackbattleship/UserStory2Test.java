package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes de aceitação da User Story 2 (escolher um nickname).
 * Usa os métodos do Page Object {@link UserStory2}.
 */
public class UserStory2Test {

    private static final String NICKNAME = "Tomas129831";

    private WebDriver driver;
    private UserStory2 page;

    /** Abre o Chrome, maximiza a janela e abre a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
        page.abrirPagina();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário UserStoryTest2: o jogador escolhe "Play vs robot", escreve o
     * nickname, confirma, e o nickname aparece no jogo.
     */
    @Test
    @DisplayName("US2 - O nickname escolhido aparece no jogo")
    public void nicknameApareceNoJogo() {
        page.recusarCookiesSeAparecer();
        page.clicarPlayVsRobot();
        page.escreverNickname(NICKNAME);
        page.confirmarNickname();

        assertEquals(NICKNAME, page.obterNicknameMostrado(NICKNAME));
    }
}