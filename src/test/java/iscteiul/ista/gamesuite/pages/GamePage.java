package iscteiul.ista.gamesuite.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto (Page Object) da página de um jogo de Batalha Naval em curso.
 * <p>
 * Tem o nome do jogador, a grelha com a frota do jogador e a grelha do adversário.
 */
public class GamePage {

    /** Número de casas ocupadas pela frota completa. */
    public static final int CASAS_FROTA_COMPLETA = 17;

    /** Nome do jogador mostrado no jogo. */
    @FindBy(css = ".text-end > .text-truncate")
    private SelenideElement nomeJogador;

    /** Casas da grelha ocupadas pelos navios do jogador. */
    @FindBy(xpath = "//*[contains(@class,'ship-cell')]")
    private ElementsCollection casasNavio;

    /** Zona da grelha do adversário; fica com a classe "disable" quando não é a vez do jogador. */
    @FindBy(css = "div.opponent")
    private SelenideElement zonaAdversario;

    /**
     * Devolve o nome do jogador mostrado no jogo (US2).
     *
     * @return o elemento com o nome do jogador
     */
    public SelenideElement nomeJogador() {
        return nomeJogador;
    }

    /**
     * Devolve as casas da grelha ocupadas por navios do jogador (US6).
     *
     * @return a coleção de casas com navio
     */
    public ElementsCollection casasNavio() {
        return casasNavio;
    }

    /**
     * Devolve uma casa da grelha do adversário (a segunda tabela da página).
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     * @return a casa
     */
    private SelenideElement casaAdversario(int linha, int coluna) {
        return $x("(//table[contains(@class,'table-board')])[2]"
                + "//td[contains(@class,'cell-" + linha + "-" + coluna + "')]");
    }

    /**
     * Espera que seja a vez do jogador, ou seja, que a zona do adversário deixe de estar desativada.
     */
    public void esperarPelaMinhaVez() {
        zonaAdversario.shouldBe(visible);
        sleep(2000);
        zonaAdversario.shouldNotHave(cssClass("disable"));
    }

    /**
     * Dispara sobre uma casa da grelha do adversário (US7).
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     * @return esta página
     */
    public GamePage dispararEm(int linha, int coluna) {
        esperarPelaMinhaVez();
        casaAdversario(linha, coluna).click();
        return this;
    }

    /**
     * Devolve a marca deixada numa casa do adversário depois de um disparo:
     * "no-hit" se foi água, "hit" se acertou num navio (US7).
     *
     * @param linha  a linha da casa
     * @param coluna a coluna da casa
     * @return o elemento da marca
     */
    public SelenideElement marcaNaCasa(int linha, int coluna) {
        return casaAdversario(linha, coluna).$x(".//*[contains(@class,'hit')]");
    }
}