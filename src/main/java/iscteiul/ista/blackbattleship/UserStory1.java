package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class do cenário de teste UserStoryTest1.
 * <p>
 * <b>US1</b> – Como visitante, quero ver as regras do jogo na página principal,
 * para saber como se joga antes de começar.
 */
public class UserStory1 extends BasePage {

    /** Parágrafo da página principal que descreve as regras do jogo. */
    private static final By RULES_PARAGRAPH = By.cssSelector(".cms-content > p:nth-child(3)");

    /**
     * Cria a Page Object da US1.
     *
     * @param driver WebDriver que controla o browser
     */
    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /**
     * Obtém o texto das regras do jogo apresentado na página principal.
     *
     * @return texto do parágrafo das regras
     */
    public String getRulesText() {
        return waitVisible(RULES_PARAGRAPH).getText();
    }
}
