package iscteiul.ista.blackbattleship.homepage129819.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

/**
 * US14: "Como visitante, quero consultar as estratégias e as FAQ, para melhorar o meu jogo."
 */
@Epic("Battleship Online")
@Feature("Estratégias e FAQ")
public class StrategyFaqTest extends BaseTest {

    /** A página mostra a secção de estratégias. */
    @Test
    @Story("US14 - Consultar estratégias e FAQ")
    @Description("Abrir a página principal e verificar que a secção de estratégias está visível.")
    public void strategySectionIsVisible() {
        openHomePage().shouldShowStrategySection();
    }

    /** A página mostra a secção de perguntas frequentes. */
    @Test
    @Story("US14 - Consultar estratégias e FAQ")
    @Description("Abrir a página principal e verificar que a secção de FAQ está visível.")
    public void faqSectionIsVisible() {
        openHomePage().shouldShowFaqSection();
    }
}
