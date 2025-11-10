// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ColorAttribute.java

package soot.xml;


public class ColorAttribute
{

    public ColorAttribute(int red, int green, int blue, boolean fg, String type)
    {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.fg = fg ? 1 : 0;
        analysisType = type;
    }

    public int red()
    {
        return red;
    }

    public int green()
    {
        return green;
    }

    public int blue()
    {
        return blue;
    }

    public int fg()
    {
        return fg;
    }

    public String analysisType()
    {
        return analysisType;
    }

    private final int red;
    private final int green;
    private final int blue;
    private final int fg;
    private final String analysisType;
}
