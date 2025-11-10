// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntOpTag.java

package soot.dexpler.tags;

import soot.tagkit.Tag;

public class IntOpTag
    implements Tag
{

    public IntOpTag()
    {
    }

    public String getName()
    {
        return "IntOpTag";
    }

    public byte[] getValue()
    {
        return new byte[1];
    }

    public static final String NAME = "IntOpTag";
}
