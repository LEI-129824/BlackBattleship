package iscteiul.ista.gamesuite.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Página-objeto (Page Object) da página inicial da Batalha Naval em papergames.io,
 * antes de começar um jogo.
 * <p>
 * Os elementos são localizados com {@link FindBy} e injetados pelo Selenide
 * (padrão Page Factory). Os testes só usam os métodos desta classe.
 */
public class GameLobbyPage {

    /** Endereço da página da Batalha Naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" do popup de cookies, que nem sempre aparece. */
    @FindBy(css = ".fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[contains(normalize-space(),'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /** Botão "Play online", que procura um adversário aleatório. */
    @FindBy(xpath = "//button[contains(normalize-space(),'Play online')]")
    private SelenideElement playOnlineButton;

    /** Campo do nickname na janela de registo. */
    @FindBy(xpath = "//mat-dialog-container//input[@type='text']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" da janela de registo. */
    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private SelenideElement continueButton;

    /** Botão "Cancel", que só aparece enquanto se procura adversário. */
    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    private SelenideElement cancelSearchButton;

    /**
     * Abre a página da Batalha Naval e recusa os cookies, se o popup aparecer.
     *
     * @return a página, com os elementos inicializados
     */
    public static GameLobbyPage openPage() {
        GameLobbyPage lobby = open(URL, GameLobbyPage.class);
        lobby.recusarCookiesSeAparecer();
        return lobby;
    }

    /**
     * Recusa os cookies se o popup aparecer nos primeiros 5 segundos.
     * Se não aparecer, não faz nada.
     */
    public void recusarCookiesSeAparecer() {
        try {
            doNotConsentButton.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError e) {
            // O popup não apareceu, não há nada a recusar.
        }
    }

    /**
     * Escreve o nickname na janela de registo e confirma com "Continue".
     *
     * @param nickname o nickname a usar
     */
    private void registarNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.click();
    }

    /**
     * Começa um jogo contra o robô com o nickname indicado (US2, US6, US7).
     *
     * @param nickname o nickname a usar
     * @return a página do jogo
     */
    public GamePage jogarContraRobo(String nickname) {
        playVsRobotButton.click();
        registarNickname(nickname);
        return page(GamePage.class);
    }

    /**
     * Começa a procurar um adversário online com o nickname indicado (US5).
     *
     * @param nickname o nickname a usar
     * @return esta página, que passa a mostrar a procura de adversário
     */
    public GameLobbyPage jogarOnline(String nickname) {
        playOnlineButton.click();
        registarNickname(nickname);
        return this;
    }

    /**
     * Devolve o botão "Cancel" da procura de adversário (US5).
     *
     * @return o botão de cancelar a procura
     */
    public SelenideElement botaoCancelarProcura() {
        return cancelSearchButton;
    }

    /**
     * Cancela a procura de adversário e espera que o botão "Cancel" desapareça (US5).
     */
    public void cancelarProcura() {
        cancelSearchButton.click();
        cancelSearchButton.shouldBe(hidden);
    }
}