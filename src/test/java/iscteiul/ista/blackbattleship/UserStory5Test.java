package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação da User Story 5 (jogar online contra um adversário aleatório).
 * Usa os métodos do Page Object {@link UserStory5}.
 */
public class UserStory5Test {

    private static final String NICKNAME = "Tomas129831";

    private WebDriver driver;
    private UserStory5 page;

    /** Abre o Chrome, maximiza a janela e abre a página do jogo antes de cada teste. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory5(driver);
        page.abrirPagina();
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    /**
     * Cenário UserStoryTest5: o jogador escolhe "Play online", escreve o nickname
     * e confirma. O site começa a procurar adversário, o que se verifica pelo botão
     * "Cancel". No fim, a procura é cancelada.
     */
    @Test
    @DisplayName("US5 - Jogar online inicia a procura de um adversário")
    public void playOnlineProcuraAdversario() {
        page.recusarCookiesSeAparecer();
        page.clicarPlayOnline();
        page.escreverNickname(NICKNAME);
        page.confirmarNickname();

        assertEquals("Cancel", page.obterTextoBotaoCancelar());
        assertTrue(page.cancelarProcura());
    }
}