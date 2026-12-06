package iscteiul.ista.blackbattleship.us129839;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest2.
 * <p>
 * <b>US2</b> – Como jogador, quero escolher um nickname, para ser identificado pelos outros jogadores.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory2}.
 */
public class UserStory2Test {

    /** Nickname válido usado nos testes. */
    private static final String NICKNAME = "Tester129839";

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory2 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory2(driver);
        page.setWindowSize(1552, 832);
        page.open();
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Um nickname com menos de 3 caracteres não é aceite: o botão "Continue"
     * fica desativado e aparece uma mensagem de validação.
     */
    @Test
    @DisplayName("US2 - Nickname demasiado curto não é aceite")
    public void shortNicknameIsRejected() {
        page.clickPlayVsRobot();
        assertFalse(page.isContinueEnabled(), "Sem nickname, o botão Continue deve estar desativado");

        page.typeNickname("ab");

        assertFalse(page.isContinueEnabled(), "Com 2 caracteres, o botão Continue deve continuar desativado");
        assertTrue(page.getValidationMessage().contains("3 characters"),
                "Deve aparecer o aviso do mínimo de 3 caracteres, mas foi: " + page.getValidationMessage());
    }

    /**
     * Um nickname válido é aceite e aparece associado ao jogador quando a partida arranca.
     */
    @Test
    @DisplayName("US2 - Nickname válido aparece associado ao jogador")
    public void validNicknameIsShownInGame() {
        page.clickPlayVsRobot();
        page.typeNickname(NICKNAME);
        assertTrue(page.isContinueEnabled(), "Com um nickname válido, o botão Continue deve ficar ativo");

        page.clickContinue();

        assertTrue(page.getPlayersInfo().contains(NICKNAME),
                "O nickname escolhido deve aparecer na zona dos jogadores");
    }
}
