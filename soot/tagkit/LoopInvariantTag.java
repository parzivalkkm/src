// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopInvariantTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            StringTag

public class LoopInvariantTag extends StringTag
{

    public LoopInvariantTag(String s)
    {
        super(s);
    }

    public String getName()
    {
        return "LoopInvariantTag";
    }

    public static final String NAME = "LoopInvariantTag";
}
