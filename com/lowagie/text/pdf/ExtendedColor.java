// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.awt.Color;

public abstract class ExtendedColor extends Color
{

    public ExtendedColor(int i)
    {
        super(0, 0, 0);
        type = i;
    }

    public ExtendedColor(int i, float f, float f1, float f2)
    {
        super(normalize(f), normalize(f1), normalize(f2));
        type = i;
    }

    public int getType()
    {
        return type;
    }

    public static int getType(Color color)
    {
        if(color instanceof ExtendedColor)
            return ((ExtendedColor)color).getType();
        else
            return 0;
    }

    static final float normalize(float f)
    {
        if(f < 0.0F)
            return 0.0F;
        if(f > 1.0F)
            return 1.0F;
        else
            return f;
    }

    private static final long serialVersionUID = 0x25c8d4ffff6a72b0L;
    public static final int TYPE_RGB = 0;
    public static final int TYPE_GRAY = 1;
    public static final int TYPE_CMYK = 2;
    public static final int TYPE_SEPARATION = 3;
    public static final int TYPE_PATTERN = 4;
    public static final int TYPE_SHADING = 5;
    protected int type;
}
