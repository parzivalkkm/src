// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AlternativeHypothesis.java

package org.apache.commons.math3.stat.inference;


public final class AlternativeHypothesis extends Enum
{

    public static AlternativeHypothesis[] values()
    {
        return (AlternativeHypothesis[])$VALUES.clone();
    }

    public static AlternativeHypothesis valueOf(String name)
    {
        return (AlternativeHypothesis)Enum.valueOf(org/apache/commons/math3/stat/inference/AlternativeHypothesis, name);
    }

    private AlternativeHypothesis(String s, int i)
    {
        super(s, i);
    }

    public static final AlternativeHypothesis TWO_SIDED;
    public static final AlternativeHypothesis GREATER_THAN;
    public static final AlternativeHypothesis LESS_THAN;
    private static final AlternativeHypothesis $VALUES[];

    static 
    {
        TWO_SIDED = new AlternativeHypothesis("TWO_SIDED", 0);
        GREATER_THAN = new AlternativeHypothesis("GREATER_THAN", 1);
        LESS_THAN = new AlternativeHypothesis("LESS_THAN", 2);
        $VALUES = (new AlternativeHypothesis[] {
            TWO_SIDED, GREATER_THAN, LESS_THAN
        });
    }
}
