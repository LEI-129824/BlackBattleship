package iscteiul.ista.mainpagesuite.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página-objeto (Page Object) da página principal do jogo Battleship em papergames.io.
 * <p>
 * Os elementos da página são localizados com {@link FindBy} e injetados pelo
 * Selenide (padrão Page Factory). Os testes só usam os métodos desta classe,
 * nunca os localizadores diretamente.
 */
public class BattleshipHomePage {

    /** URL da página principal do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Parágrafo com as regras do jogo. */
    @FindBy(css = ".cms-content > p:nth-child(3)")
    private SelenideElement rulesParagraph;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[contains(.,'friend')]")
    private SelenideElement playWithFriendButton;

    /** Campo do nickname na janela "Who are you?". */
    @FindBy(css = "input[placeholder='Nickname']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" da janela "Who are you?". */
    @FindBy(xpath = "//button[contains(.,'Continue')]")
    private SelenideElement continueButton;

    /** Link de convite gerado para o amigo. */
    @FindBy(css = ".copy-text > span")
    private SelenideElement inviteLink;

    /** Botão "Create tournament". */
    @FindBy(xpath = "//*[self::a or self::button][contains(.,'Create tournament')]")
    private SelenideElement createTournamentButton;

    /** Link para o jogo Tic Tac Toe na lista de jogos da barra lateral. */
    @FindBy(xpath = "//a[contains(@href,'/en/tic-tac-toe')]")
    private SelenideElement ticTacToeLink;

    /**
     * Abrir a página principal do jogo Battleship.
     *
     * @return a página principal, com os elementos inicializados
     */
    public static BattleshipHomePage openPage() {
        return open(URL, BattleshipHomePage.class);
    }

    /**
     * Devolve o parágrafo com as regras do jogo (US1).
     *
     * @return elemento com o texto das regras
     */
    public SelenideElement rules() {
        return rulesParagraph;
    }

    /**
     * Clicar em "Play with a friend" e indicar o nickname na janela "Who are you?" (US4).
     * <p>
     * O browser dos testes começa sempre sem sessão iniciada, por isso o site pede o nickname.
     *
     * @param nickname nickname a usar no jogo
     * @return esta página, para encadear chamadas
     */
    public BattleshipHomePage playWithFriend(String nickname) {
        playWithFriendButton.click();
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.click();
        return this;
    }

    /**
     * Devolve o link de convite gerado para o amigo (US4).
     *
     * @return elemento com o link de convite
     */
    public SelenideElement inviteLink() {
        return inviteLink;
    }

    /**
     * Clicar em "Create tournament" (US10).
     *
     * @return a página de criação de torneio
     */
    public TournamentCreationPage createTournament() {
        createTournamentButton.click();
        return page(TournamentCreationPage.class);
    }

    /**
     * Clicar no jogo "Tic Tac Toe" na lista de jogos (US12).
     *
     * @return a página do jogo Tic Tac Toe
     */
    public TicTacToePage openTicTacToe() {
        ticTacToeLink.click();
        return page(TicTacToePage.class);
    }
}
