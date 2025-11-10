// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleLineNumberTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class JimpleLineNumberTag
    implements Tag
{

    public JimpleLineNumberTag(int ln)
    {
        startLineNumber = ln;
        endLineNumber = ln;
    }

    public JimpleLineNumberTag(int startLn, int endLn)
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

    public String getName()
    {
        return "JimpleLineNumberTag";
    }

    public byte[] getValue()
    {
        return new byte[2];
    }

    public String toString()
    {
        return (new StringBuilder()).append("Jimple Line Tag: ").append(startLineNumber).toString();
    }

    public static final String NAME = "JimpleLineNumberTag";
    private final int startLineNumber;
    private final int endLineNumber;
}
