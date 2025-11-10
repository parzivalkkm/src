// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepNormalizerMode.java

package org.apache.commons.math3.ode.sampling;


public final class StepNormalizerMode extends Enum
{

    public static StepNormalizerMode[] values()
    {
        return (StepNormalizerMode[])$VALUES.clone();
    }

    public static StepNormalizerMode valueOf(String name)
    {
        return (StepNormalizerMode)Enum.valueOf(org/apache/commons/math3/ode/sampling/StepNormalizerMode, name);
    }

    private StepNormalizerMode(String s, int i)
    {
        super(s, i);
    }

    public static final StepNormalizerMode INCREMENT;
    public static final StepNormalizerMode MULTIPLES;
    private static final StepNormalizerMode $VALUES[];

    static 
    {
        INCREMENT = new StepNormalizerMode("INCREMENT", 0);
        MULTIPLES = new StepNormalizerMode("MULTIPLES", 1);
        $VALUES = (new StepNormalizerMode[] {
            INCREMENT, MULTIPLES
        });
    }
}
