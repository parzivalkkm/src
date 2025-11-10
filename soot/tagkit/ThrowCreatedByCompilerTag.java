// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThrowCreatedByCompilerTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class ThrowCreatedByCompilerTag
    implements Tag
{

    public ThrowCreatedByCompilerTag()
    {
    }

    public String getName()
    {
        return "ThrowCreatedByCompilerTag";
    }

    public byte[] getValue()
    {
        throw new RuntimeException("ThrowCreatedByCompilerTag has no value for bytecode");
    }

    public static final String NAME = "ThrowCreatedByCompilerTag";
}
