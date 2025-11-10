// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectOpTag.java

package soot.dexpler.tags;

import soot.tagkit.Tag;

public class ObjectOpTag
    implements Tag
{

    public ObjectOpTag()
    {
    }

    public String getName()
    {
        return "ObjectOpTag";
    }

    public byte[] getValue()
    {
        return new byte[1];
    }

    public static final String NAME = "ObjectOpTag";
}
