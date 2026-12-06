package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário de teste UserStoryTest12.
 * <p>
 * <b>US12</b> – Como visitante, quero navegar para outros jogos da plataforma,
 * para experimentar outros jogos.
 */
public class UserStory12 extends BasePage {

    /** Link para o jogo "Tic Tac Toe" na lista de jogos da barra lateral. */
    private static final By TIC_TAC_TOE_LINK = By.xpath("//a[contains(@href,'/en/tic-tac-toe')]");

    /** Título da página do jogo Tic Tac Toe. */
    private static final By GAME_TITLE = By.cssSelector(".h3");

    /**
     * Cria a Page Object da US12.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory12(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicar no jogo "Tic Tac Toe" na lista de jogos.
     */
    public void clickTicTacToe() {
        click(TIC_TAC_TOE_LINK);
    }

    /**
     * Esperar que a página do jogo carregue e devolver o seu título.
     *
     * @return título da página do jogo (ex.: "Play Tic Tac Toe Online")
     */
    public String getGameTitle() {
        return waitVisible(GAME_TITLE).getText();
    }
}
