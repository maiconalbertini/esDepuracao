package br.engenheirosagaz.apiDepuracao.saidas;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;
import br.engenheirosagaz.apiDepuracao.nucleo.SaidaDepuracao;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;

/**
 * Implementacao de SaidaDepuracao que exibe as mensagens em uma janela Swing.
 * Cria uma interface grafica simples com um painel de texto para mostrar a saida da depuracao.
 */
public class SaidaSwing implements SaidaDepuracao {

    private final JTextPane painelTexto;
    private final StyledDocument documento;

    /**
     * Construtor que inicializa a janela Swing para a saida de depuracao.
     * Configura um JFrame com um JTextPane para exibir as mensagens.
     */
    public SaidaSwing() {
        JFrame janela = new JFrame("Depuracao - Saida Swing");
        painelTexto = new JTextPane();
        painelTexto.setEditable(false);
        painelTexto.setFont(new Font("Consolas", Font.PLAIN, 13));

        documento = painelTexto.getStyledDocument();

        janela.add(new JScrollPane(painelTexto));
        janela.setSize(800, 500);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }

    /**
     * Imprime uma mensagem com a cor padrao.
     *
     * @param mensagem A mensagem a ser impressa.
     */
    @Override
    public void imprimir(String mensagem) {
        imprimir(mensagem, CorDepuracao.PADRAO);
    }

    /**
     * Imprime uma mensagem colorida no painel de texto Swing.
     * A operacao e executada na Event Dispatch Thread do Swing para garantir a seguranca da thread.
     *
     * @param mensagem A mensagem a ser impressa.
     * @param cor      A cor da mensagem.
     */
    @Override
    public void imprimir(String mensagem, CorDepuracao cor) {
        SwingUtilities.invokeLater(() -> {
            try {
                Style estilo = painelTexto.addStyle("estilo", null);
                StyleConstants.setForeground(estilo, obterCor(cor));
                documento.insertString(documento.getLength(), mensagem + "\n", estilo);
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Converte uma CorDepuracao em uma cor do AWT (java.awt.Color).
     *
     * @param cor A CorDepuracao a ser convertida.
     * @return A cor AWT correspondente.
     */
    private Color obterCor(CorDepuracao cor) {
        return switch (cor) {
            case VERMELHO -> Color.RED;
            case VERDE -> new Color(0, 150, 0);
            case AZUL -> new Color(30, 144, 255);
            case AMARELO -> new Color(210, 180, 0);
            default -> Color.BLACK;
        };
    }

    /**
     * Metodo para fechar a saida. Para a SaidaSwing, nao ha acao necessaria.
     */
    @Override
    public void fechar() {
    }
}