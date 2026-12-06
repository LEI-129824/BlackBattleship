package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class do cenário de teste UserStoryTest4.
 * <p>
 * <b>US4</b> – Como jogador, quero jogar com um amigo através de um link de convite, para jogar com quem eu escolher.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory4}.
 */
public class UserStory4Test {

    /** WebDriver que controla o browser Chrome. */
    private WebDriver driver;

    /** Page Object da user story em teste. */
    private UserStory4 page;

    /**
     * Abre o browser, a página principal do jogo e define o tamanho da janela.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        page = new UserStory4(driver);
        page.open();
        page.setWindowSize(1552, 832);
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
     * Clicar no botão "Play with a friend", indicar o nickname (se for pedido)
     * e verificar que é apresentado o link de convite para partilhar com o amigo.
     */
    @Test
    @DisplayName("US4 - Jogar com um amigo gera um link de convite")
    public void playWithFriendGeneratesInviteLink() {
        page.clickPlayWithFriend();
        page.enterNicknameIfAsked("Tester129824");
        String link = page.getInviteLink();

        assertNotNull(link, "O link de convite deve existir");
        assertTrue(link.startsWith("https://papergames.io/"),
                "O link de convite deve ser um endereço do papergames.io, mas foi: " + link);
    }
}
