package br.engenheirosagaz.apiDepuracao.anotacoes;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotacao para marcar campos que representam um status a ser depurado.
 * O valor do campo sera exibido com um rotulo e cor especificos.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface DepurarStatus {
    /**
     * O rotulo obrigatorio para descrever o status na saida de depuracao.
     *
     * @return O rotulo do status.
     */
    String rotulo();

    /**
     * A cor a ser usada para a saida de depuracao do status.
     *
     * @return A cor da depuracao.
     */
    CorDepuracao cor() default CorDepuracao.PADRAO;
}
