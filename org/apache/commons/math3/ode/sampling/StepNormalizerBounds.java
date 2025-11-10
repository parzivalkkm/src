// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepNormalizerBounds.java

package org.apache.commons.math3.ode.sampling;


public final class StepNormalizerBounds extends Enum
{

    public static StepNormalizerBounds[] values()
    {
        return (StepNormalizerBounds[])$VALUES.clone();
    }

    public static StepNormalizerBounds valueOf(String name)
    {
        return (StepNormalizerBounds)Enum.valueOf(org/apache/commons/math3/ode/sampling/StepNormalizerBounds, name);
    }

    private StepNormalizerBounds(String s, int i, boolean first, boolean last)
    {
        super(s, i);
        this.first = first;
        this.last = last;
    }

    public boolean firstIncluded()
    {
        return first;
    }

    public boolean lastIncluded()
    {
        return last;
    }

    public static final StepNormalizerBounds NEITHER;
    public static final StepNormalizerBounds FIRST;
    public static final StepNormalizerBounds LAST;
    public static final StepNormalizerBounds BOTH;
    private final boolean first;
    private final boolean last;
    private static final StepNormalizerBounds $VALUES[];

    static 
    {
        NEITHER = new StepNormalizerBounds("NEITHER", 0, false, false);
        FIRST = new StepNormalizerBounds("FIRST", 1, true, false);
        LAST = new StepNormalizerBounds("LAST", 2, false, true);
        BOTH = new StepNormalizerBounds("BOTH", 3, true, true);
        $VALUES = (new StepNormalizerBounds[] {
            NEITHER, FIRST, LAST, BOTH
        });
    }
}
