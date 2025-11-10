// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceLineNumberTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class SourceLineNumberTag
    implements Tag
{

    public SourceLineNumberTag(int ln)
    {
        startLineNumber = ln;
        endLineNumber = ln;
    }

    public SourceLineNumberTag(int startLn, int endLn)
    {
        startLineNumber = startLn;
        endLineNumber = endLn;
    }

    public int getLineNumber()
    {
        return startLineNumber;
    }

    public int getStartLineNumber()
    {
        return startLineNumber;
    }

    public int getEndLineNumber()
    {
        return endLineNumber;
    }

    public void setLineNumber(int value)
    {
        startLineNumber = value;
        endLineNumber = value;
    }

    public void setStartLineNumber(int value)
    {
        startLineNumber = value;
    }

    public void setEndLineNumber(int value)
    {
        endLineNumber = value;
    }

    public String getName()
    {
        return "SourceLineNumberTag";
    }

    public byte[] getValue()
    {
        return new byte[2];
    }

    public String toString()
    {
        return String.valueOf(startLineNumber);
    }

    public static final String NAME = "SourceLineNumberTag";
    protected int startLineNumber;
    protected int endLineNumber;
}
