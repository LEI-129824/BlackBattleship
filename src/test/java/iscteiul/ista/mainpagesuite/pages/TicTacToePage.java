package iscteiul.ista.mainpagesuite.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Página-objeto (Page Object) da página do jogo Tic Tac Toe em papergames.io.
 */
public class TicTacToePage {

    /** Título da página do jogo ("Play Tic Tac Toe Online"). */
    @FindBy(css = ".h3")
    private SelenideElement title;

    /**
     * Devolve o título da página do jogo Tic Tac Toe.
     *
     * @return elemento do título
     */
    public SelenideElement title() {
        return title;
    }
}
