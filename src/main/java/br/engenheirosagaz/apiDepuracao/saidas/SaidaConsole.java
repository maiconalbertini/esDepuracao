package br.engenheirosagaz.apiDepuracao.saidas;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.SaidaDepuracao;

/**
 * Implementacao de SaidaDepuracao que imprime as mensagens no console.
 * Suporta a exibicao de mensagens coloridas usando codigos de escape ANSI.
 */
public class SaidaConsole implements SaidaDepuracao {

    /**
     * Imprime uma mensagem no console.
     *
     * @param mensagem A mensagem a ser impressa.
     */
    @Override
    public void imprimir(String mensagem) {
        System.out.println(mensagem);
    }

    /**
     * Imprime uma mensagem colorida no console usando codigos de escape ANSI.
     *
     * @param mensagem A mensagem a ser impressa.
     * @param cor      A cor da mensagem.
     */
    @Override
    public void imprimir(String mensagem, CorDepuracao cor) {
        String ansi = switch (cor) {
            case VERMELHO -> "\u001B[31m";
            case VERDE -> "\u001B[32m";
            case AZUL -> "\u001B[34m";
            case AMARELO -> "\u001B[33m";
            default -> "";
        };
        System.out.println(ansi + mensagem + "\u001B[0m");
    }

    /**
     * Metodo para fechar a saida. Para a SaidaConsole, nao ha acao necessaria.
     */
    @Override
    public void fechar() {
    }
}
