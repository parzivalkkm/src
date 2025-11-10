// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllowedSolution.java

package org.apache.commons.math3.analysis.solvers;


public final class AllowedSolution extends Enum
{

    public static AllowedSolution[] values()
    {
        return (AllowedSolution[])$VALUES.clone();
    }

    public static AllowedSolution valueOf(String name)
    {
        return (AllowedSolution)Enum.valueOf(org/apache/commons/math3/analysis/solvers/AllowedSolution, name);
    }

    private AllowedSolution(String s, int i)
    {
        super(s, i);
    }

    public static final AllowedSolution ANY_SIDE;
    public static final AllowedSolution LEFT_SIDE;
    public static final AllowedSolution RIGHT_SIDE;
    public static final AllowedSolution BELOW_SIDE;
    public static final AllowedSolution ABOVE_SIDE;
    private static final AllowedSolution $VALUES[];

    static 
    {
        ANY_SIDE = new AllowedSolution("ANY_SIDE", 0);
        LEFT_SIDE = new AllowedSolution("LEFT_SIDE", 1);
        RIGHT_SIDE = new AllowedSolution("RIGHT_SIDE", 2);
        BELOW_SIDE = new AllowedSolution("BELOW_SIDE", 3);
        ABOVE_SIDE = new AllowedSolution("ABOVE_SIDE", 4);
        $VALUES = (new AllowedSolution[] {
            ANY_SIDE, LEFT_SIDE, RIGHT_SIDE, BELOW_SIDE, ABOVE_SIDE
        });
    }
}
