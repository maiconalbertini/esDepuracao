package br.engenheirosagaz.apiDepuracao.anotacoes;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;

import java.lang.annotation.*;

/**
 * Anotacao para marcar campos do tipo matriz (double[][]) que devem ser depurados.
 * A matriz sera formatada e exibida com um rotulo e cor especificos.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface DepurarMatriz {
    /**
     * O rotulo a ser exibido para a matriz na saida de depuracao.
     *
     * @return O rotulo da matriz.
     */
    String rotulo() default "";

    /**
     * A cor a ser usada para a saida de depuracao da matriz.
     *
     * @return A cor da depuracao.
     */
    CorDepuracao cor() default CorDepuracao.PADRAO;
}
