// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DctNormalization.java

package org.apache.commons.math3.transform;


public final class DctNormalization extends Enum
{

    public static DctNormalization[] values()
    {
        return (DctNormalization[])$VALUES.clone();
    }

    public static DctNormalization valueOf(String name)
    {
        return (DctNormalization)Enum.valueOf(org/apache/commons/math3/transform/DctNormalization, name);
    }

    private DctNormalization(String s, int i)
    {
        super(s, i);
    }

    public static final DctNormalization STANDARD_DCT_I;
    public static final DctNormalization ORTHOGONAL_DCT_I;
    private static final DctNormalization $VALUES[];

    static 
    {
        STANDARD_DCT_I = new DctNormalization("STANDARD_DCT_I", 0);
        ORTHOGONAL_DCT_I = new DctNormalization("ORTHOGONAL_DCT_I", 1);
        $VALUES = (new DctNormalization[] {
            STANDARD_DCT_I, ORTHOGONAL_DCT_I
        });
    }
}
