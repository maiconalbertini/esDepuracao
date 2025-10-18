package br.engenheirosagaz.apiDepuracao.nucleo;

/**
 * Interface para saida de mensagens de depuracao.
 */
public interface SaidaDepuracao {
    /**
     * Imprime uma mensagem de depuracao.
     *
     * @param mensagem A mensagem a ser impressa.
     */
    void imprimir(String mensagem);

    /**
     * Imprime uma mensagem de depuracao com uma cor especifica.
     *
     * @param mensagem A mensagem a ser impressa.
     * @param cor      A cor da mensagem.
     */
    void imprimir(String mensagem, CorDepuracao cor);

    /**
     * Fecha a saida de depuracao.
     */
    void fechar();
}