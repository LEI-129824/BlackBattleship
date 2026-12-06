package iscteiul.ista.blackbattleship.homepage129819.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object do ecrã de jogo do Battleship, que aparece quando uma partida arranca.
 */
public class GamePage {

    /** Zona do tabuleiro de jogo. */
    @FindBy(css = ".scrollable-flex")
    private SelenideElement board;

    /**
     * Verifica que o tabuleiro de jogo está visível.
     *
     * @return esta página
     */
    @Step("Verificar que o tabuleiro de jogo está visível")
    public GamePage shouldShowBoard() {
        board.shouldBe(visible);
        return this;
    }
}
