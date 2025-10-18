package br.engenheirosagaz.apiDepuracao.nucleo.formatadores;

/**
 * Implementacao de um formatador de depuracao que exibe os dados em formato de tabela.
 * Permite configurar a largura da coluna, indentacao e numero de casas decimais.
 */
public class FormatadorTabela implements FormatadorDepuracao {

    private int casasDecimais = 3;
    private int larguraColuna = 10;
    private String indentacao = "  "; // indentacao da primeira coluna

    /**
     * Define a largura das colunas na tabela.
     *
     * @param largura A largura da coluna (minimo de 5).
     */
    public void definirLarguraColuna(int largura) {
        this.larguraColuna = Math.max(5, largura);
    }

    /**
     * Define a string de indentacao para a primeira coluna.
     *
     * @param indentacao A string de indentacao.
     */
    public void definirIndentacao(String indentacao) {
        this.indentacao = indentacao;
    }

    /**
     * Define o numero de casas decimais a serem usadas na formatacao de valores numericos.
     *
     * @param casas O numero de casas decimais (deve ser nao negativo).
     */
    @Override
    public void definirCasasDecimais(int casas) {
        this.casasDecimais = Math.max(0, casas);
    }

    /**
     * Formata um valor generico. Se for um Double, formata com a largura da coluna
     * e o numero de casas decimais definidos. Caso contrario, retorna a representacao
     * de string do objeto.
     *
     * @param valor O valor a ser formatado.
     * @return O valor formatado como uma String.
     */
    @Override
    public String formatar(Object valor) {
        if (valor instanceof Double d)
            return String.format("%" + larguraColuna + "." + casasDecimais + "f", d);
        return String.valueOf(valor);
    }

    /**
     * Formata um vetor de doubles em uma unica linha, com cada elemento
     * alinhado em colunas.
     *
     * @param vetor O vetor de doubles a ser formatado.
     * @return O vetor formatado como uma String.
     */
    @Override
    public String formatar(double[] vetor) {
        StringBuilder sb = new StringBuilder(indentacao + "[ ");
        String formato = "%" + larguraColuna + "." + casasDecimais + "f ";
        for (double v : vetor)
            sb.append(String.format(formato, v));
        sb.append("]");
        return sb.toString();
    }

    /**
     * Formata uma matriz de doubles em formato de tabela, com cada elemento
     * alinhado em colunas. Cada linha da matriz e impressa em uma nova linha.
     *
     * @param matriz A matriz de doubles a ser formatada.
     * @return A matriz formatada como uma String.
     */
    @Override
    public String formatar(double[][] matriz) {
        StringBuilder sb = new StringBuilder();
        String formato = "%" + larguraColuna + "." + casasDecimais + "f ";

        // ✅ aplica indentacao na primeira linha tambem
        boolean primeiraLinha = true;
        for (double[] linha : matriz) {
            if (!primeiraLinha) sb.append("\n");
            sb.append(indentacao);
            for (double v : linha)
                sb.append(String.format(formato, v));
            primeiraLinha = false;
        }

        return sb.toString();
    }
}
