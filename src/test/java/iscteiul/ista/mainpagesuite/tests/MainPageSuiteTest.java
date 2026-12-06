package iscteiul.ista.mainpagesuite.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.mainpagesuite.pages.BattleshipHomePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Test suite de aceitação (Selenide) da página principal do jogo Battleship em papergames.io.
 * <p>
 * Cobre as user stories US1, US4, US10 e US12 do Product Backlog (aluno 129824),
 * usando as páginas-objeto do pacote {@code iscteiul.ista.mainpagesuite.pages}.
 * Os passos de cada teste são registados no Allure Report através do listener AllureSelenide.
 */
@DisplayName("Test suite – Página principal do Battleship (129824)")
public class MainPageSuiteTest {

    /**
     * Configura o Selenide (browser, tamanho da janela, tempo de espera)
     * e liga o registo dos passos no Allure Report.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1552x832";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /**
     * Fecha o browser no fim de cada teste, para cada teste começar numa sessão limpa.
     */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /**
     * Desliga o registo dos passos no Allure Report.
     */
    @AfterAll
    public static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    /**
     * US1 – Verificar que as regras mostram a grelha 10x10, os cinco navios (5, 4, 3, 3 e 2 casas),
     * que se dispara à vez e que quem acerta num navio volta a disparar.
     */
    @Test
    @DisplayName("US1 - As regras do jogo são apresentadas na página principal")
    public void us1RulesAreShown() {
        BattleshipHomePage home = BattleshipHomePage.openPage();

        home.rules().shouldHave(
                text("10x10 grid"),
                text("five ships, of 5, 4, 3, 3 and 2 squares"),
                text("take turns"),
                text("they can fire again"));
    }

    /**
     * US4 – Clicar em "Play with a friend", indicar o nickname e verificar
     * que é apresentado um link de convite do papergames.io.
     */
    @Test
    @DisplayName("US4 - Jogar com um amigo gera um link de convite")
    public void us4PlayWithFriendGeneratesInviteLink() {
        BattleshipHomePage home = BattleshipHomePage.openPage();

        home.playWithFriend("Tester129824")
                .inviteLink().shouldBe(visible).shouldHave(text("https://papergames.io/"));
    }

    /**
     * US10 – Clicar em "Create tournament" e verificar que é apresentada
     * a página de criação de torneio.
     */
    @Test
    @DisplayName("US10 - O botão Create tournament abre a página de criação de torneio")
    public void us10CreateTournamentOpensCreationPage() {
        BattleshipHomePage home = BattleshipHomePage.openPage();

        home.createTournament().title().shouldHave(exactText("Tournament creation"));
        webdriver().shouldHave(urlContaining("create-tournament"));
    }

    /**
     * US12 – Clicar no jogo "Tic Tac Toe" na lista de jogos e verificar
     * que é apresentada a página desse jogo.
     */
    @Test
    @DisplayName("US12 - A lista de jogos permite abrir o jogo Tic Tac Toe")
    public void us12NavigateToTicTacToe() {
        BattleshipHomePage home = BattleshipHomePage.openPage();

        home.openTicTacToe().title().shouldHave(exactText("Play Tic Tac Toe Online"));
        webdriver().shouldHave(urlContaining("/tic-tac-toe"));
    }
}
