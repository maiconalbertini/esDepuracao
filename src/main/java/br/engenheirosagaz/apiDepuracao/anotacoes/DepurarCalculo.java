package br.engenheirosagaz.apiDepuracao.anotacoes;

import br.engenheirosagaz.apiDepuracao.nucleo.CorDepuracao;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotacao para marcar campos numericos que representam um calculo a ser depurado.
 * Permite formatar o numero com um rotulo, unidade e numero de casas decimais especificos.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface DepurarCalculo {
    /**
     * O rotulo obrigatorio para descrever o calculo na saida de depuracao.
     *
     * @return O rotulo do calculo.
     */
    String rotulo();

    /**
     * A unidade de medida para o valor do calculo (ex: "m", "kg", "s").
     *
     * @return A unidade do calculo.
     */
    String unidade() default "";

    /**
     * O numero de casas decimais a serem exibidas para o valor do calculo.
     *
     * @return O numero de casas decimais.
     */
    int casasDecimais() default 2;

    /**
     * A cor a ser usada para a saida de depuracao do calculo.
     *
     * @return A cor da depuracao.
     */
    CorDepuracao cor() default CorDepuracao.PADRAO;
}
