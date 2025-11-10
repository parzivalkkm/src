// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SquareNeighbourhood.java

package org.apache.commons.math3.ml.neuralnet;


public final class SquareNeighbourhood extends Enum
{

    public static SquareNeighbourhood[] values()
    {
        return (SquareNeighbourhood[])$VALUES.clone();
    }

    public static SquareNeighbourhood valueOf(String name)
    {
        return (SquareNeighbourhood)Enum.valueOf(org/apache/commons/math3/ml/neuralnet/SquareNeighbourhood, name);
    }

    private SquareNeighbourhood(String s, int i)
    {
        super(s, i);
    }

    public static final SquareNeighbourhood VON_NEUMANN;
    public static final SquareNeighbourhood MOORE;
    private static final SquareNeighbourhood $VALUES[];

    static 
    {
        VON_NEUMANN = new SquareNeighbourhood("VON_NEUMANN", 0);
        MOORE = new SquareNeighbourhood("MOORE", 1);
        $VALUES = (new SquareNeighbourhood[] {
            VON_NEUMANN, MOORE
        });
    }
}
