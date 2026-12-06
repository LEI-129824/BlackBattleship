package iscteiul.ista.blackbattleship.homepage129819.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object da página principal do jogo Battleship (https://papergames.io/en/battleship).
 * <p>
 * Segue o padrão Page Object Model com Page Factory do Selenide: os elementos são
 * declarados com {@code @FindBy} e inicializados por {@code Selenide.page(...)}.
 * Os testes só usam os métodos desta classe e nunca os localizadores.
 */
public class BattleshipHomePage {

    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement cookiesDeclineButton;

    /** Contentor do diálogo de cookies. */
    @FindBy(css = ".fc-dialog-container")
    private SelenideElement cookiesDialog;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[.//*[normalize-space()='Play vs robot']]")
    private SelenideElement playVsRobotButton;

    /** Campo de nickname do diálogo "Who are you?". */
    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" do diálogo do nickname (só fica ativo com um nickname válido). */
    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Continue']")
    private SelenideElement continueButton;

    /** Título do leaderboard diário (inclui a contagem decrescente). */
    @FindBy(xpath = "//span[starts-with(normalize-space(),'Daily leaderboard')]")
    private SelenideElement leaderboardTitle;

    /** Avatares dos jogadores listados na tabela do leaderboard (um por linha). */
    @FindBy(xpath = "//table//img[@alt='avatar image']")
    private ElementsCollection leaderboardPlayers;

    /** Título da secção de estratégias. */
    @FindBy(xpath = "//h2[normalize-space()='Battleships strategy: tactics to win']")
    private SelenideElement strategyHeading;

    /** Título da secção de perguntas frequentes. */
    @FindBy(xpath = "//h2[normalize-space()='Frequently asked questions']")
    private SelenideElement faqHeading;

    /** Link "Shop" do menu de navegação. */
    @FindBy(css = "a[href='/en/shop']")
    private SelenideElement shopLink;

    /**
     * Recusa o consentimento de cookies, caso o diálogo apareça.
     *
     * @return esta página
     */
    @Step("Recusar o consentimento de cookies, se for pedido")
    public BattleshipHomePage declineCookiesIfPresent() {
        try {
            cookiesDeclineButton.shouldBe(visible, Duration.ofSeconds(5));
        } catch (AssertionError dialogNotShown) {
            return this;
        }
        cookiesDeclineButton.click();
        cookiesDialog.should(disappear);
        return this;
    }

    /** Clica em "Play vs robot". Aparece então o diálogo do nickname. */
    @Step("Clicar em \"Play vs robot\"")
    public void clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Preenche o nickname no diálogo "Who are you?" e confirma.
     *
     * @param nickname o nickname a usar na partida
     * @return a página do jogo, onde aparece o tabuleiro
     */
    @Step("Indicar o nickname {nickname} e continuar")
    public GamePage enterNicknameAndContinue(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(enabled).click();
        return page(GamePage.class);
    }

    /**
     * Verifica que o leaderboard diário está visível.
     *
     * @return esta página
     */
    @Step("Verificar que o leaderboard diário está visível")
    public BattleshipHomePage shouldShowDailyLeaderboard() {
        leaderboardTitle.shouldBe(visible);
        return this;
    }

    /**
     * Conta os jogadores listados no leaderboard, depois de este carregar.
     *
     * @return o número de jogadores listados
     */
    @Step("Contar os jogadores do leaderboard")
    public int leaderboardPlayerCount() {
        return leaderboardPlayers.shouldHave(CollectionCondition.sizeGreaterThan(0)).size();
    }

    /**
     * Verifica que a secção de estratégias está visível.
     *
     * @return esta página
     */
    @Step("Verificar que a secção de estratégias está visível")
    public BattleshipHomePage shouldShowStrategySection() {
        strategyHeading.shouldBe(visible);
        return this;
    }

    /**
     * Verifica que a secção de perguntas frequentes (FAQ) está visível.
     *
     * @return esta página
     */
    @Step("Verificar que a secção de FAQ está visível")
    public BattleshipHomePage shouldShowFaqSection() {
        faqHeading.shouldBe(visible);
        return this;
    }

    /**
     * Clica no link "Shop" do menu.
     *
     * @return a página da loja
     */
    @Step("Clicar em \"Shop\"")
    public ShopPage clickShop() {
        shopLink.shouldBe(visible).click();
        return page(ShopPage.class);
    }
}
