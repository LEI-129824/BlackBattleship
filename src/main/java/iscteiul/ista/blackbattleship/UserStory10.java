package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário de teste UserStoryTest10.
 * <p>
 * <b>US10</b> – Como organizador, quero criar um torneio,
 * para organizar um campeonato entre vários jogadores.
 */
public class UserStory10 extends BasePage {

    /** Botão "Create tournament". */
    private static final By CREATE_TOURNAMENT_BUTTON =
            By.xpath("//*[self::a or self::button][contains(.,'Create tournament')]");

    /** Título principal da página de criação de torneio. */
    private static final By PAGE_TITLE = By.cssSelector("h1");

    /**
     * Cria a Page Object da US10.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory10(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicar no botão "Create tournament".
     */
    public void clickCreateTournament() {
        click(CREATE_TOURNAMENT_BUTTON);
    }

    /**
     * Esperar que a página de criação de torneio carregue e devolver o seu título.
     *
     * @return título da página (ex.: "Tournament creation")
     */
    public String getPageTitle() {
        return waitVisible(PAGE_TITLE).getText();
    }
}
