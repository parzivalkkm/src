// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyntheticParamTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class SyntheticParamTag
    implements Tag
{

    public SyntheticParamTag()
    {
    }

    public String toString()
    {
        return "SyntheticParam";
    }

    public String getName()
    {
        return "SyntheticParamTag";
    }

    public String getInfo()
    {
        return "SyntheticParam";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("SyntheticParamTag has no value for bytecode");
    }

    public static final String NAME = "SyntheticParamTag";
}
