package br.engenheirosagaz.apiDepuracao.nucleo;

import br.engenheirosagaz.apiDepuracao.anotacoes.Depurar;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarCalculo;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarMatriz;
import br.engenheirosagaz.apiDepuracao.anotacoes.DepurarStatus;

import java.lang.reflect.Field;

/**
 * Processa um objeto para extrair e exibir informacoes de depuracao com base em anotacoes.
 */
public class ProcessadorDepuracao {

    /**
     * Processa o objeto fornecido, inspecionando suas anotacoes de depuracao para registrar informacoes.
     * Percorre os campos do objeto e, para cada anotacao de depuracao encontrada, formata e registra
     * a informacao correspondente usando o GerenciadorDepuracao.
     *
     * @param objeto O objeto a ser processado.
     */
    public static void processar(Object objeto) {
        if (objeto == null) return;

        Class<?> classe = objeto.getClass();
        Depurar anotClasse = classe.getAnnotation(Depurar.class);
        if (anotClasse != null) {
            GerenciadorDepuracao.registrar("Classe: " + classe.getSimpleName(),
                    NivelDepuracao.INFO, anotClasse.cor());
        }

        for (Field campo : classe.getDeclaredFields()) {
            campo.setAccessible(true);
            try {
                Object valor = campo.get(objeto);

                // --- Depurar padrao ---
                if (campo.isAnnotationPresent(Depurar.class)) {
                    Depurar a = campo.getAnnotation(Depurar.class);
                    GerenciadorDepuracao.registrar(a.rotulo() + " = " + valor,
                            NivelDepuracao.INFO, a.cor());
                }

                // --- Depurar Matriz ---
                else if (campo.isAnnotationPresent(DepurarMatriz.class)) {
                    DepurarMatriz a = campo.getAnnotation(DepurarMatriz.class);
                    double[][] matriz = (double[][]) valor;
                    String texto = GerenciadorDepuracao.getFormatador().formatar(matriz);
                    GerenciadorDepuracao.registrar(a.rotulo() + ":\n" + texto,
                            NivelDepuracao.INFO, a.cor());
                }

                // --- Depurar Calculo ---
                else if (campo.isAnnotationPresent(DepurarCalculo.class)) {
                    DepurarCalculo a = campo.getAnnotation(DepurarCalculo.class);
                    double numero = valor instanceof Number n ? n.doubleValue() : 0.0;
                    String linha = formatarLinhaCalculo(a.rotulo(), numero, a.casasDecimais(), a.unidade());
                    GerenciadorDepuracao.registrar(linha, NivelDepuracao.INFO, a.cor());
                }

                // --- Depurar Status ---
                else if (campo.isAnnotationPresent(DepurarStatus.class)) {
                    DepurarStatus a = campo.getAnnotation(DepurarStatus.class);
                    String linha = formatarLinhaStatus(a.rotulo(), String.valueOf(valor));
                    GerenciadorDepuracao.registrar(linha, NivelDepuracao.INFO, a.cor());
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Formata uma linha de texto para exibir um calculo.
     * A linha contem um rotulo, um valor numerico formatado e uma unidade.
     *
     * @param rotulo O rotulo para o valor.
     * @param valor O valor numerico.
     * @param casas O numero de casas decimais a serem exibidas.
     * @param unidade A unidade de medida do valor.
     * @return A linha de calculo formatada.
     */
    private static String formatarLinhaCalculo(String rotulo, double valor, int casas, String unidade) {
        String rotuloFormatado = ajustarRotulo(rotulo);
        String valorFormatado = String.format("%12." + casas + "f", valor);
        if (!unidade.isEmpty()) valorFormatado += " " + unidade;
        return rotuloFormatado + ": " + valorFormatado;
    }

    /**
     * Formata uma linha de texto para exibir um status.
     * A linha contem um rotulo e o valor do status.
     *
     * @param rotulo O rotulo para o status.
     * @param status O valor do status.
     * @return A linha de status formatada.
     */
    private static String formatarLinhaStatus(String rotulo, String status) {
        String rotuloFormatado = ajustarRotulo(rotulo);
        return rotuloFormatado + ": " + status;
    }

    /**
     * Ajusta o comprimento de um rotulo para um tamanho fixo, preenchendo com pontos se for mais curto
     * ou truncando se for mais longo que o definido em ConstantesDepuracao.TAMANHO_ROTULO.
     *
     * @param rotulo O rotulo a ser ajustado.
     * @return O rotulo ajustado.
     */
    private static String ajustarRotulo(String rotulo) {
        int tamanhoMax = ConstantesDepuracao.TAMANHO_ROTULO;
        if (rotulo.length() > tamanhoMax) rotulo = rotulo.substring(0, tamanhoMax);
        StringBuilder sb = new StringBuilder(rotulo);
        while (sb.length() < tamanhoMax) sb.append(".");
        return sb.toString();
    }
}