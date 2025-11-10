// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongOpTag.java

package soot.dexpler.tags;

import soot.tagkit.Tag;

public class LongOpTag
    implements Tag
{

    public LongOpTag()
    {
    }

    public String getName()
    {
        return "LongOpTag";
    }

    public byte[] getValue()
    {
        return new byte[1];
    }

    public static final String NAME = "LongOpTag";
}
