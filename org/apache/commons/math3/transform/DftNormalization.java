// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DftNormalization.java

package org.apache.commons.math3.transform;


public final class DftNormalization extends Enum
{

    public static DftNormalization[] values()
    {
        return (DftNormalization[])$VALUES.clone();
    }

    public static DftNormalization valueOf(String name)
    {
        return (DftNormalization)Enum.valueOf(org/apache/commons/math3/transform/DftNormalization, name);
    }

    private DftNormalization(String s, int i)
    {
        super(s, i);
    }

    public static final DftNormalization STANDARD;
    public static final DftNormalization UNITARY;
    private static final DftNormalization $VALUES[];

    static 
    {
        STANDARD = new DftNormalization("STANDARD", 0);
        UNITARY = new DftNormalization("UNITARY", 1);
        $VALUES = (new DftNormalization[] {
            STANDARD, UNITARY
        });
    }
}
