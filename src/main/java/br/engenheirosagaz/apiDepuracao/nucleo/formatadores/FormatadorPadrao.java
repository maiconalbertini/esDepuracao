package br.engenheirosagaz.apiDepuracao.nucleo.formatadores;

/**
 * Implementacao padrao de um formatador de depuracao.
 * Formata valores numericos com um numero especifico de casas decimais
 * e converte outros objetos para sua representacao de string.
 */
public class FormatadorPadrao implements FormatadorDepuracao {

    private int casasDecimais = 3;

    /**
     * Define o numero de casas decimais a serem usadas na formatacao.
     *
     * @param casas O numero de casas decimais (deve ser nao negativo).
     */
    @Override
    public void definirCasasDecimais(int casas) {
        this.casasDecimais = Math.max(0, casas);
    }

    /**
     * Formata um valor generico. Se for um Double, formata com o numero
     * de casas decimais definido. Caso contrario, retorna a representacao
     * de string do objeto.
     *
     * @param valor O valor a ser formatado.
     * @return O valor formatado como uma String.
     */
    @Override
    public String formatar(Object valor) {
        if (valor instanceof Double d)
            return String.format("%." + casasDecimais + "f", d);
        return String.valueOf(valor);
    }

    /**
     * Formata um vetor de doubles, com cada elemento formatado
     * com o numero de casas decimais definido.
     *
     * @param vetor O vetor de doubles a ser formatado.
     * @return O vetor formatado como uma String.
     */
    @Override
    public String formatar(double[] vetor) {
        StringBuilder sb = new StringBuilder("[ ");
        String formato = "%." + casasDecimais + "f ";
        for (double v : vetor)
            sb.append(String.format(formato, v));
        sb.append("]");
        return sb.toString();
    }

    /**
     * Formata uma matriz de doubles, com cada elemento formatado
     * com o numero de casas decimais definido. Cada linha da matriz
     * e impressa em uma nova linha.
     *
     * @param matriz A matriz de doubles a ser formatada.
     * @return A matriz formatada como uma String.
     */
    @Override
    public String formatar(double[][] matriz) {
        StringBuilder sb = new StringBuilder();
        String formato = "%." + casasDecimais + "f ";
        for (double[] linha : matriz) {
            sb.append("[ ");
            for (double v : linha)
                sb.append(String.format(formato, v));
            sb.append("]\n");
        }
        return sb.toString().trim();
    }
}
