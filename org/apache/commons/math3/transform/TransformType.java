// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformType.java

package org.apache.commons.math3.transform;


public final class TransformType extends Enum
{

    public static TransformType[] values()
    {
        return (TransformType[])$VALUES.clone();
    }

    public static TransformType valueOf(String name)
    {
        return (TransformType)Enum.valueOf(org/apache/commons/math3/transform/TransformType, name);
    }

    private TransformType(String s, int i)
    {
        super(s, i);
    }

    public static final TransformType FORWARD;
    public static final TransformType INVERSE;
    private static final TransformType $VALUES[];

    static 
    {
        FORWARD = new TransformType("FORWARD", 0);
        INVERSE = new TransformType("INVERSE", 1);
        $VALUES = (new TransformType[] {
            FORWARD, INVERSE
        });
    }
}
