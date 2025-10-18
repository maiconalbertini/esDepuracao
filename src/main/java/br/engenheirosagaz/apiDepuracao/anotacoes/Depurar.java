package br.engenheirosagaz.apiDepuracao.anotacoes;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;

import java.lang.annotation.*;

/**
 * Anotacao para marcar campos, metodos ou classes que devem ser depurados.
 * Permite a especificacao de um rotulo e uma cor para a saida de depuracao.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.TYPE})
public @interface Depurar {
    /**
     * O rotulo a ser exibido na saida de depuracao.
     * Se nao for especificado, um rotulo padrao pode ser usado.
     *
     * @return O rotulo da depuracao.
     */
    String rotulo() default "";

    /**
     * A cor a ser usada para a saida de depuracao.
     * O padrao e a cor padrao do sistema.
     *
     * @return A cor da depuracao.
     */
    CorDepuracao cor() default CorDepuracao.PADRAO;
}
