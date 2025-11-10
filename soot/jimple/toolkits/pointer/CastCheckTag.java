// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastCheckTag.java

package soot.jimple.toolkits.pointer;

import soot.tagkit.Tag;

public class CastCheckTag
    implements Tag
{

    CastCheckTag(boolean eliminateCheck)
    {
        this.eliminateCheck = eliminateCheck;
    }

    public String getName()
    {
        return "CastCheckTag";
    }

    public byte[] getValue()
    {
        return (new byte[] {
            (byte)(eliminateCheck ? 1 : 0)
        });
    }

    public String toString()
    {
        if(eliminateCheck)
            return "This cast check can be eliminated.";
        else
            return "This cast check should NOT be eliminated.";
    }

    public boolean canEliminateCheck()
    {
        return eliminateCheck;
    }

    public static final String NAME = "CastCheckTag";
    private final boolean eliminateCheck;
}
