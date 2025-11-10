// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagTuple.java

package org.yaml.snakeyaml.tokens;


public final class TagTuple
{

    public TagTuple(String handle, String suffix)
    {
        if(suffix == null)
        {
            throw new NullPointerException("Suffix must be provided.");
        } else
        {
            this.handle = handle;
            this.suffix = suffix;
            return;
        }
    }

    public String getHandle()
    {
        return handle;
    }

    public String getSuffix()
    {
        return suffix;
    }

    private final String handle;
    private final String suffix;
}
