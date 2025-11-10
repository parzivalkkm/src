// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TiesStrategy.java

package org.apache.commons.math3.stat.ranking;


public final class TiesStrategy extends Enum
{

    public static TiesStrategy[] values()
    {
        return (TiesStrategy[])$VALUES.clone();
    }

    public static TiesStrategy valueOf(String name)
    {
        return (TiesStrategy)Enum.valueOf(org/apache/commons/math3/stat/ranking/TiesStrategy, name);
    }

    private TiesStrategy(String s, int i)
    {
        super(s, i);
    }

    public static final TiesStrategy SEQUENTIAL;
    public static final TiesStrategy MINIMUM;
    public static final TiesStrategy MAXIMUM;
    public static final TiesStrategy AVERAGE;
    public static final TiesStrategy RANDOM;
    private static final TiesStrategy $VALUES[];

    static 
    {
        SEQUENTIAL = new TiesStrategy("SEQUENTIAL", 0);
        MINIMUM = new TiesStrategy("MINIMUM", 1);
        MAXIMUM = new TiesStrategy("MAXIMUM", 2);
        AVERAGE = new TiesStrategy("AVERAGE", 3);
        RANDOM = new TiesStrategy("RANDOM", 4);
        $VALUES = (new TiesStrategy[] {
            SEQUENTIAL, MINIMUM, MAXIMUM, AVERAGE, RANDOM
        });
    }
}
