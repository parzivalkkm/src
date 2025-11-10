// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Key.java

package soot.xml;

import java.io.PrintWriter;

public class Key
{

    public Key(int r, int g, int b, String k)
    {
        red = r;
        green = g;
        blue = b;
        key = k;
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

    public String key()
    {
        return key;
    }

    public String aType()
    {
        return aType;
    }

    public void aType(String s)
    {
        aType = s;
    }

    public void print(PrintWriter writerOut)
    {
        writerOut.println((new StringBuilder()).append("<key red=\"").append(red()).append("\" green=\"").append(green()).append("\" blue=\"").append(blue()).append("\" key=\"").append(key()).append("\" aType=\"").append(aType()).append("\"/>").toString());
    }

    private final int red;
    private final int green;
    private final int blue;
    private final String key;
    private String aType;
}
