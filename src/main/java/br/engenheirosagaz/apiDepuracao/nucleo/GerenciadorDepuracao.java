package br.engenheirosagaz.apiDepuracao.nucleo;

import br.engenheirosagaz.apiDepuracao.nucleo.formatadores.FormatadorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.formatadores.FormatadorPadrao;
import br.engenheirosagaz.apiDepuracao.nucleo.formatadores.FormatadorTabela;
import br.engenheirosagaz.apiDepuracao.saidas.SaidaArquivo;
import br.engenheirosagaz.apiDepuracao.saidas.SaidaConsole;
import br.engenheirosagaz.apiDepuracao.saidas.SaidaSwing;

/**
 * Gerencia o processo de depuracao, controlando a saida, nivel e formatacao das mensagens.
 */
public class GerenciadorDepuracao {

    private static TipoSaida tipoSaida = TipoSaida.CONSOLE;
    private static NivelDepuracao nivel = NivelDepuracao.INFO;
    private static SaidaDepuracao saida = new SaidaConsole();
    private static FormatadorDepuracao formatador = new FormatadorTabela();

    // ===============================
    // CONFIGURACOES
    // ===============================

    /**
     * Define o tipo de saida para as mensagens de depuracao.
     *
     * @param tipo O tipo de saida (CONSOLE, ARQUIVO, SWING).
     */
    public static void definirSaida(TipoSaida tipo) {
        tipoSaida = tipo;
        saida = switch (tipo) {
            case CONSOLE -> new SaidaConsole();
            case ARQUIVO -> new SaidaArquivo("log_dep.txt");
            case SWING -> new SaidaSwing();
        };
    }

    /**
     * Define o nivel minimo de depuracao para que as mensagens sejam exibidas.
     *
     * @param n O nivel de depuracao (INFO, AVISO, ERRO).
     */
    public static void definirNivel(NivelDepuracao n) {
        nivel = n;
    }

    /**
     * Define o formatador para as mensagens de depuracao.
     *
     * @param f O formatador a ser utilizado.
     */
    public static void definirFormatador(FormatadorDepuracao f) {
        formatador = f;
    }

    // ✅ getters necessarios

    /**
     * Obtem o formatador de depuracao atualmente configurado.
     *
     * @return O formatador de depuracao.
     */
    public static FormatadorDepuracao getFormatador() {
        return formatador;
    }

    /**
     * Obtem a saida de depuracao atualmente configurada.
     *
     * @return A saida de depuracao.
     */
    public static SaidaDepuracao getSaida() {
        return saida;
    }

    /**
     * Obtem o nivel de depuracao atualmente configurado.
     *
     * @return O nivel de depuracao.
     */
    public static NivelDepuracao getNivel() {
        return nivel;
    }

    /**
     * Obtem o tipo de saida de depuracao atualmente configurado.
     *
     * @return O tipo de saida de depuracao.
     */
    public static TipoSaida getTipoSaida() {
        return tipoSaida;
    }

    // ===============================
    // REGISTRO DE MENSAGENS
    // ===============================

    /**
     * Registra uma mensagem de depuracao com nivel e cor especificos.
     * A mensagem so sera impressa se o nivel fornecido for maior ou igual ao nivel configurado.
     *
     * @param mensagem A mensagem a ser registrada.
     * @param n        O nivel da mensagem.
     * @param cor      A cor da mensagem.
     */
    public static void registrar(String mensagem, NivelDepuracao n, CorDepuracao cor) {
        if (n.ordinal() >= nivel.ordinal()) {
            saida.imprimir(mensagem, cor);
        }
    }

    /**
     * Registra uma mensagem de depuracao com o nivel e cor padrao.
     *
     * @param mensagem A mensagem a ser registrada.
     */
    public static void registrar(String mensagem) {
        registrar(mensagem, nivel, CorDepuracao.PADRAO);
    }

    // ===============================
    // ENCERRAMENTO
    // ===============================

    /**
     * Fecha a saida de depuracao, liberando quaisquer recursos.
     */
    public static void fechar() {
        saida.fechar();
    }
}
