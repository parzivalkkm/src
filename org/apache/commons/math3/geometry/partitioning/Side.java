// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Side.java

package org.apache.commons.math3.geometry.partitioning;


public final class Side extends Enum
{

    public static Side[] values()
    {
        return (Side[])$VALUES.clone();
    }

    public static Side valueOf(String name)
    {
        return (Side)Enum.valueOf(org/apache/commons/math3/geometry/partitioning/Side, name);
    }

    private Side(String s, int i)
    {
        super(s, i);
    }

    public static final Side PLUS;
    public static final Side MINUS;
    public static final Side BOTH;
    public static final Side HYPER;
    private static final Side $VALUES[];

    static 
    {
        PLUS = new Side("PLUS", 0);
        MINUS = new Side("MINUS", 1);
        BOTH = new Side("BOTH", 2);
        HYPER = new Side("HYPER", 3);
        $VALUES = (new Side[] {
            PLUS, MINUS, BOTH, HYPER
        });
    }
}
