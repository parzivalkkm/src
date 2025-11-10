// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DstNormalization.java

package org.apache.commons.math3.transform;


public final class DstNormalization extends Enum
{

    public static DstNormalization[] values()
    {
        return (DstNormalization[])$VALUES.clone();
    }

    public static DstNormalization valueOf(String name)
    {
        return (DstNormalization)Enum.valueOf(org/apache/commons/math3/transform/DstNormalization, name);
    }

    private DstNormalization(String s, int i)
    {
        super(s, i);
    }

    public static final DstNormalization STANDARD_DST_I;
    public static final DstNormalization ORTHOGONAL_DST_I;
    private static final DstNormalization $VALUES[];

    static 
    {
        STANDARD_DST_I = new DstNormalization("STANDARD_DST_I", 0);
        ORTHOGONAL_DST_I = new DstNormalization("ORTHOGONAL_DST_I", 1);
        $VALUES = (new DstNormalization[] {
            STANDARD_DST_I, ORTHOGONAL_DST_I
        });
    }
}
