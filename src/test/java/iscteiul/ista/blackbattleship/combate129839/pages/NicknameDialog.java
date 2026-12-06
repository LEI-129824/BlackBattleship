package iscteiul.ista.blackbattleship.combate129839.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object da janela "Who are you?", onde o jogador escolhe o nickname
 * antes de começar uma partida.
 */
public class NicknameDialog {

    /** Campo do nickname. */
    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" (só fica ativo com um nickname válido). */
    @FindBy(xpath = "//mat-dialog-container//button[@type='submit']")
    private SelenideElement continueButton;

    /** Mensagem por baixo do campo do nickname. */
    @FindBy(css = "mat-dialog-container form p")
    private SelenideElement validationMessage;

    /**
     * Escreve o nickname no campo (sem confirmar).
     *
     * @param nickname o nickname a escrever
     * @return esta janela
     */
    @Step("Escrever o nickname \"{nickname}\"")
    public NicknameDialog typeNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        return this;
    }

    /**
     * Verifica que o botão "Continue" está desativado.
     *
     * @return esta janela
     */
    @Step("Verificar que o botão \"Continue\" está desativado")
    public NicknameDialog shouldNotAllowContinue() {
        continueButton.shouldBe(visible).shouldBe(disabled);
        return this;
    }

    /**
     * Verifica que a mensagem de validação contém o texto indicado.
     *
     * @param expected texto esperado
     * @return esta janela
     */
    @Step("Verificar a mensagem de validação \"{expected}\"")
    public NicknameDialog shouldShowMessage(String expected) {
        validationMessage.shouldHave(text(expected));
        return this;
    }

    /**
     * Escreve o nickname e confirma, numa partida contra o robot.
     *
     * @param nickname o nickname a usar
     * @return o ecrã da partida
     */
    @Step("Indicar o nickname \"{nickname}\" e começar a partida")
    public GamePage continueToGame(String nickname) {
        confirm(nickname);
        return page(GamePage.class);
    }

    /**
     * Escreve o nickname e clica em "Continue".
     *
     * @param nickname o nickname a usar
     */
    private void confirm(String nickname) {
        typeNickname(nickname);
        continueButton.shouldBe(enabled).click();
    }
}
