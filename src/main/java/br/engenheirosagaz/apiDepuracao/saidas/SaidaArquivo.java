package br.engenheirosagaz.apiDepuracao.saidas;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.SaidaDepuracao;

import java.io.*;

/**
 * Implementacao de SaidaDepuracao que escreve as mensagens em um arquivo de log.
 * As mensagens sao anexadas ao final do arquivo especificado.
 */
public class SaidaArquivo implements SaidaDepuracao {

    private final PrintWriter escritor;

    /**
     * Construtor que abre o arquivo de log para escrita.
     * Se o arquivo nao existir, ele sera criado. As mensagens serao anexadas.
     *
     * @param caminhoArquivo O caminho para o arquivo de log.
     * @throws RuntimeException Se ocorrer um erro ao abrir o arquivo.
     */
    public SaidaArquivo(String caminhoArquivo) {
        try {
            escritor = new PrintWriter(new FileWriter(caminhoArquivo, true));
        } catch (IOException e) {
            throw new RuntimeException("Erro ao abrir arquivo de log: " + caminhoArquivo, e);
        }
    }

    /**
     * Imprime uma mensagem no arquivo de log.
     *
     * @param mensagem A mensagem a ser impressa.
     */
    @Override
    public void imprimir(String mensagem) {
        escritor.println(mensagem);
        escritor.flush();
    }

    /**
     * Imprime uma mensagem no arquivo de log. A cor e ignorada.
     *
     * @param mensagem A mensagem a ser impressa.
     * @param cor      A cor da mensagem (ignorada).
     */
    @Override
    public void imprimir(String mensagem, CorDepuracao cor) {
        imprimir(mensagem); // sem cor no arquivo
    }

    /**
     * Fecha o arquivo de log.
     */
    @Override
    public void fechar() {
        escritor.close();
    }
}
