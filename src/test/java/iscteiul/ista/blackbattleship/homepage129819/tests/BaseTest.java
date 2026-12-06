package iscteiul.ista.blackbattleship.homepage129819.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.homepage129819.pages.BattleshipHomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Classe base dos testes da suite: configura o Selenide, liga o Allure
 * (passos e capturas de ecrã nos relatórios) e fecha o browser no fim de cada teste.
 */
public abstract class BaseTest {

    /** Configuração global do Selenide, feita uma só vez. */
    @BeforeAll
    public static void configureSelenide() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1400x832";
        Configuration.baseUrl = "https://papergames.io";
        Configuration.timeout = 10_000;
        Configuration.pageLoadTimeout = 30_000;
    }

    /** Liga o Allure ao Selenide antes de cada teste. */
    @BeforeEach
    public void addAllureListener() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Desliga o Allure e fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        SelenideLogger.removeListener("AllureSelenide");
        closeWebDriver();
    }

    /**
     * Abre a página principal do jogo e recusa o consentimento de cookies.
     *
     * @return a página principal
     */
    protected BattleshipHomePage openHomePage() {
        return open("/en/battleship", BattleshipHomePage.class).declineCookiesIfPresent();
    }
}
