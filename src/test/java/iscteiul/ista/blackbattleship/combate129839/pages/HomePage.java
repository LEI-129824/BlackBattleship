package iscteiul.ista.blackbattleship.combate129839.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object da página principal do jogo Battleship (https://papergames.io/en/battleship).
 * <p>
 * Segue os padrões Page Object Model e Page Factory: os elementos são declarados com
 * {@code @FindBy} e inicializados pelo Selenide ({@code Selenide.open(..., HomePage.class)}).
 */
public class HomePage {

    /** Botão "Do not consent" do aviso de cookies. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement declineCookiesButton;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[contains(.,'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    /**
     * Recusa o consentimento de cookies, caso o aviso apareça em até 5 segundos.
     *
     * @return esta página
     */
    @Step("Recusar o consentimento de cookies, se for pedido")
    public HomePage declineCookiesIfPresent() {
        try {
            declineCookiesButton.shouldBe(visible, Duration.ofSeconds(5)).click();
            declineCookiesButton.should(disappear);
        } catch (AssertionError avisoNaoApareceu) {
            // O aviso de cookies não apareceu: segue o teste.
        }
        return this;
    }

    /**
     * Clica em "Play vs robot", o que abre a janela do nickname.
     *
     * @return a janela "Who are you?"
     */
    @Step("Clicar em \"Play vs robot\"")
    public NicknameDialog clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        return page(NicknameDialog.class);
    }

    /**
     * Verifica que a página principal está visível (botão "Play vs robot" à vista).
     *
     * @return esta página
     */
    @Step("Verificar que voltou à página principal")
    public HomePage shouldBeVisible() {
        playVsRobotButton.shouldBe(visible);
        return this;
    }
}
