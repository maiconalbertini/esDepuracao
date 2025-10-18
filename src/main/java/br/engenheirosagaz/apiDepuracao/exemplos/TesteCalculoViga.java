package br.engenheirosagaz.apiDepuracao.exemplos;

import br.engenheirosagaz.apiDepuracao.anotacoes.Depurar;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarCalculo;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarStatus;
import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.GerenciadorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.ProcessadorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.TipoSaida;

/**
 * Classe de exemplo para demonstrar a depuracao de um calculo de viga.
 * Utiliza as anotacoes @DepurarCalculo e @DepurarStatus para exibir
 * resultados e verificacoes de engenharia de forma estruturada.
 */
@Depurar(rotulo = "Calculo de Viga", cor = CorDepuracao.VERDE)
public class TesteCalculoViga {

    /**
     * O momento fletor maximo calculado para a viga.
     */
    @DepurarCalculo(rotulo = "Momento fletor maximo", unidade = "kN.m", casasDecimais = 2, cor = CorDepuracao.AZUL)
    private double momentoMaximo = 1250.3478;

    /**
     * O esforco cortante maximo calculado para a viga.
     */
    @DepurarCalculo(rotulo = "Esforco cortante maximo", unidade = "kN", casasDecimais = 1)
    private double esforcoCortante = 85.2;

    /**
     * O status da verificacao da flecha da viga.
     */
    @DepurarStatus(rotulo = "Verificacao da flecha", cor = CorDepuracao.VERMELHO)
    private String statusFlecha = "Nao Atende";

    /**
     * O status da verificacao da resistencia da viga.
     */
    @DepurarStatus(rotulo = "Verificacao de resistencia", cor = CorDepuracao.VERDE)
    private String statusResistencia = "Atende";

    /**
     * Metodo principal que executa a depuracao do calculo da viga.
     * Configura a saida para o console e processa uma instancia da classe.
     *
     * @param args Argumentos da linha de comando (nao utilizados).
     */
    public static void main(String[] args) {
        GerenciadorDepuracao.definirSaida(TipoSaida.CONSOLE);
        ProcessadorDepuracao.processar(new TesteCalculoViga());
    }
}