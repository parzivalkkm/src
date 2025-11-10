// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConjugateGradientFormula.java

package org.apache.commons.math3.optimization.general;


/**
 * @deprecated Class ConjugateGradientFormula is deprecated
 */

public final class ConjugateGradientFormula extends Enum
{

    public static ConjugateGradientFormula[] values()
    {
        return (ConjugateGradientFormula[])$VALUES.clone();
    }

    public static ConjugateGradientFormula valueOf(String name)
    {
        return (ConjugateGradientFormula)Enum.valueOf(org/apache/commons/math3/optimization/general/ConjugateGradientFormula, name);
    }

    private ConjugateGradientFormula(String s, int i)
    {
        super(s, i);
    }

    public static final ConjugateGradientFormula FLETCHER_REEVES;
    public static final ConjugateGradientFormula POLAK_RIBIERE;
    private static final ConjugateGradientFormula $VALUES[];

    static 
    {
        FLETCHER_REEVES = new ConjugateGradientFormula("FLETCHER_REEVES", 0);
        POLAK_RIBIERE = new ConjugateGradientFormula("POLAK_RIBIERE", 1);
        $VALUES = (new ConjugateGradientFormula[] {
            FLETCHER_REEVES, POLAK_RIBIERE
        });
    }
}
