package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário de teste UserStoryTest4.
 * <p>
 * <b>US4</b> – Como jogador, quero jogar com um amigo através de um link de convite,
 * para jogar com quem eu escolher.
 */
public class UserStory4 extends BasePage {

    /** Botão "Play with a friend". */
    private static final By PLAY_WITH_FRIEND_BUTTON = By.xpath("//button[contains(.,'friend')]");

    /** Texto com o link de convite gerado para o amigo. */
    private static final By INVITE_LINK = By.cssSelector(".copy-text > span");

    /**
     * Cria a Page Object da US4.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory4(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicar no botão "Play with a friend".
     */
    public void clickPlayWithFriend() {
        click(PLAY_WITH_FRIEND_BUTTON);
    }

    /**
     * Esperar que o link de convite seja gerado e devolvê-lo.
     *
     * @return link de convite para partilhar com o amigo
     */
    public String getInviteLink() {
        return waitVisible(INVITE_LINK).getText();
    }
}
