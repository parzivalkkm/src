// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class LineNumberTag
    implements Tag
{

    public LineNumberTag(int ln)
    {
        line_number = ln;
    }

    public String getName()
    {
        return "LineNumberTag";
    }

    public byte[] getValue()
    {
        byte v[] = new byte[2];
        v[0] = (byte)(line_number / 256);
        v[1] = (byte)(line_number % 256);
        return v;
    }

    public int getLineNumber()
    {
        return line_number;
    }

    public void setLineNumber(int value)
    {
        line_number = value;
    }

    public String toString()
    {
        return String.valueOf(line_number);
    }

    public static final String NAME = "LineNumberTag";
    protected int line_number;
}
