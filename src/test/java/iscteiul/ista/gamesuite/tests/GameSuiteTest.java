package iscteiul.ista.gamesuite.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.gamesuite.pages.GameLobbyPage;
import iscteiul.ista.gamesuite.pages.GamePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;

/**
 * Test suite de aceitação (Selenide) do fluxo de jogo da Batalha Naval em papergames.io.
 * <p>
 * Cobre as user stories US2, US5, US6 e US7 do Product Backlog (aluno 129831),
 * usando as páginas-objeto do pacote {@code iscteiul.ista.gamesuite.pages}.
 * Os passos de cada teste ficam registados no Allure Report através do listener AllureSelenide.
 */
@DisplayName("Test suite – Jogo contra o robô e online (129831)")
public class GameSuiteTest {

    private static final String NICKNAME = "Tomas129831";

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

    /** Fecha o browser no fim de cada teste, para cada teste começar numa sessão limpa. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    /** Desliga o registo dos passos no Allure Report. */
    @AfterAll
    public static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    /** US2 – Escolher um nickname e verificar que aparece no jogo. */
    @Test
    @DisplayName("US2 - O nickname escolhido aparece no jogo")
    public void us2NicknameApareceNoJogo() {
        GamePage jogo = GameLobbyPage.openPage().jogarContraRobo(NICKNAME);

        jogo.nomeJogador().shouldHave(exactText(NICKNAME));
    }

    /** US5 – Jogar online inicia a procura de adversário; no fim a procura é cancelada. */
    @Test
    @DisplayName("US5 - Jogar online inicia a procura de um adversário")
    public void us5JogarOnlineProcuraAdversario() {
        GameLobbyPage lobby = GameLobbyPage.openPage().jogarOnline(NICKNAME);

        lobby.botaoCancelarProcura().shouldBe(visible).shouldHave(exactText("Cancel"));
        lobby.cancelarProcura();
    }

    /** US6 – A frota completa (17 casas) é colocada automaticamente na grelha. */
    @Test
    @DisplayName("US6 - A frota completa é colocada automaticamente")
    public void us6FrotaColocadaAutomaticamente() {
        GamePage jogo = GameLobbyPage.openPage().jogarContraRobo(NICKNAME);

        jogo.casasNavio().shouldHave(size(GamePage.CASAS_FROTA_COMPLETA));
    }

    /** US7 – Disparar sobre uma casa do adversário deixa a casa marcada (água ou acerto). */
    @Test
    @DisplayName("US7 - Disparar marca a casa na grelha do adversário")
    public void us7DispararMarcaCasa() {
        GamePage jogo = GameLobbyPage.openPage().jogarContraRobo(NICKNAME);

        jogo.dispararEm(4, 4).marcaNaCasa(4, 4).should(exist);
    }
}