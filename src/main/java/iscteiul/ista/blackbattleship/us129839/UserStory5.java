package iscteiul.ista.blackbattleship.us129839;

import iscteiul.ista.blackbattleship.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class do cenário de teste UserStoryTest5.
 * <p>
 * <b>US5</b> – Como jogador, quero jogar online com um jogador aleatório,
 * para encontrar adversários rapidamente.
 */
public class UserStory5 extends BasePage {

    /** Botão "Play online – with a random player" da página principal. */
    private static final By PLAY_ONLINE_BUTTON = By.xpath("//button[contains(.,'Play online')]");

    /** Mensagem "Finding a random player..." mostrada enquanto se procura adversário. */
    private static final By FINDING_PLAYER_MESSAGE = By.xpath("//div[contains(.,'Finding a random player')]"
            + "[contains(@class,'display-6')]");

    /** Botão "Cancel" do ecrã de procura de adversário. */
    private static final By CANCEL_BUTTON = By.xpath("//button[normalize-space()='Cancel']");

    /**
     * Cria a Page Object da US5.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory5(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicar no botão "Play online" (com um jogador aleatório).
     */
    public void clickPlayOnline() {
        click(PLAY_ONLINE_BUTTON);
    }

    /**
     * Esperar pelo ecrã de procura de adversário e devolver a mensagem mostrada.
     *
     * @return texto da mensagem de espera
     */
    public String getFindingPlayerMessage() {
        return waitVisible(FINDING_PLAYER_MESSAGE).getText();
    }

    /**
     * Clicar em "Cancel" para deixar de procurar adversário e esperar pelo regresso
     * à página principal do jogo.
     */
    public void cancelSearch() {
        click(CANCEL_BUTTON);
        wait.until(ExpectedConditions.urlToBe(BATTLESHIP_URL));
    }
}
