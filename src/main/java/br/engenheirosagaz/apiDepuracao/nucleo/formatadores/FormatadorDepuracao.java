package br.engenheirosagaz.apiDepuracao.nucleo.formatadores;

/**
 * Interface para formatar diferentes tipos de dados para exibicao na depuracao.
 */
public interface FormatadorDepuracao {

    /**
     * Formata um valor generico (String, numero, objeto simples).
     *
     * @param valor O valor a ser formatado.
     * @return O valor formatado como uma String.
     */
    String formatar(Object valor);

    /**
     * Formata um vetor de doubles.
     *
     * @param vetor O vetor de doubles a ser formatado.
     * @return O vetor formatado como uma String.
     */
    String formatar(double[] vetor);

    /**
     * Formata uma matriz de doubles.
     *
     * @param matriz A matriz de doubles a ser formatada.
     * @return A matriz formatada como uma String.
     */
    String formatar(double[][] matriz);

    /**
     * Define o numero de casas decimais a serem usadas na formatacao de valores numericos.
     *
     * @param casas O numero de casas decimais.
     */
    void definirCasasDecimais(int casas);
}
