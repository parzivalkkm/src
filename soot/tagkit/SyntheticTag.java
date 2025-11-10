// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyntheticTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class SyntheticTag
    implements Tag
{

    public SyntheticTag()
    {
    }

    public String toString()
    {
        return "Synthetic";
    }

    public String getName()
    {
        return "SyntheticTag";
    }

    public String getInfo()
    {
        return "Synthetic";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("SyntheticTag has no value for bytecode");
    }

    public static final String NAME = "SyntheticTag";
}
