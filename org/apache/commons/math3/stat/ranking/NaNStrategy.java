// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NaNStrategy.java

package org.apache.commons.math3.stat.ranking;


public final class NaNStrategy extends Enum
{

    public static NaNStrategy[] values()
    {
        return (NaNStrategy[])$VALUES.clone();
    }

    public static NaNStrategy valueOf(String name)
    {
        return (NaNStrategy)Enum.valueOf(org/apache/commons/math3/stat/ranking/NaNStrategy, name);
    }

    private NaNStrategy(String s, int i)
    {
        super(s, i);
    }

    public static final NaNStrategy MINIMAL;
    public static final NaNStrategy MAXIMAL;
    public static final NaNStrategy REMOVED;
    public static final NaNStrategy FIXED;
    public static final NaNStrategy FAILED;
    private static final NaNStrategy $VALUES[];

    static 
    {
        MINIMAL = new NaNStrategy("MINIMAL", 0);
        MAXIMAL = new NaNStrategy("MAXIMAL", 1);
        REMOVED = new NaNStrategy("REMOVED", 2);
        FIXED = new NaNStrategy("FIXED", 3);
        FAILED = new NaNStrategy("FAILED", 4);
        $VALUES = (new NaNStrategy[] {
            MINIMAL, MAXIMAL, REMOVED, FIXED, FAILED
        });
    }
}
