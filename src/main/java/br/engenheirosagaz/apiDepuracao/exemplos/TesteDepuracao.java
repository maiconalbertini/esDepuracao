package br.engenheirosagaz.apiDepuracao.exemplos;

import br.engenheirosagaz.apiDepuracao.anotacoes.Depurar;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarMatriz;
import br.engenheirosagaz.apiDepuracao.nucleo.*;
import br.engenheirosagaz.apiDepuracao.nucleo.formatadores.FormatadorTabela;

/**
 * Classe de exemplo para demonstrar o uso da API de depuracao.
 * Esta classe utiliza as anotacoes @Depurar e @DepurarMatriz para marcar
 * campos que devem ser inspecionados pelo ProcessadorDepuracao.
 */
@Depurar(rotulo = "Classe de Teste", cor = CorDepuracao.VERDE)
public class TesteDepuracao {

    /**
     * Um campo inteiro de exemplo para depuracao.
     */
    @Depurar(rotulo = "Valor Inteiro", cor = CorDepuracao.AMARELO)
    private int x = 42;

    /**
     * Uma matriz de doubles de exemplo para depuracao.
     */
    @DepurarMatriz(rotulo = "Matriz Exemplo", cor = CorDepuracao.AZUL)
    private double[][] matriz = {
            {1.23, 45.6, 789.01},
            {2.34, 56.7, 890.12}
    };

    /**
     * Uma mensagem de string de exemplo para depuracao.
     */
    @Depurar(rotulo = "Mensagem Final", cor = CorDepuracao.VERMELHO)
    private String mensagem = "Depuracao concluida!";

    /**
     * Metodo principal que configura e executa a depuracao.
     * Define a saida, o nivel e o formatador de depuracao,
     * cria uma instancia da classe de teste e a processa.
     *
     * @param args Argumentos da linha de comando (nao utilizados).
     */
    public static void main(String[] args) {
        GerenciadorDepuracao.definirSaida(TipoSaida.SWING);
        GerenciadorDepuracao.definirNivel(NivelDepuracao.INFO);

        // Formatador com indentacao e largura customizadas
        FormatadorTabela fmt = new FormatadorTabela();
        fmt.definirCasasDecimais(2);
        fmt.definirLarguraColuna(8);
        fmt.definirIndentacao("    "); // 4 espacos
        GerenciadorDepuracao.definirFormatador(fmt);

        TesteDepuracao teste = new TesteDepuracao();
        ProcessadorDepuracao.processar(teste);

        GerenciadorDepuracao.registrar("Fim da depuracao.", NivelDepuracao.INFO, CorDepuracao.VERDE);
    }
}