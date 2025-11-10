// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class StringTag
    implements Tag
{

    public StringTag(String s, String type)
    {
        this.s = s;
        analysisType = type;
    }

    public StringTag(String s)
    {
        this(s, "Unknown");
    }

    public String toString()
    {
        return s;
    }

    public String getAnalysisType()
    {
        return analysisType;
    }

    public String getName()
    {
        return "StringTag";
    }

    public String getInfo()
    {
        return s;
    }

    public byte[] getValue()
    {
        throw new RuntimeException("StringTag has no value for bytecode");
    }

    public static final String NAME = "StringTag";
    private final String s;
    private final String analysisType;
}
