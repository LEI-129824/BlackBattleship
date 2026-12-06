package iscteiul.ista.mainpagesuite.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

/**
 * Página-objeto (Page Object) da página de criação de torneio em papergames.io.
 */
public class TournamentCreationPage {

    /** Título principal da página ("Tournament creation"). */
    @FindBy(css = "h1")
    private SelenideElement title;

    /**
     * Devolve o título da página de criação de torneio.
     *
     * @return elemento do título
     */
    public SelenideElement title() {
        return title;
    }
}
