// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourcePositionTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            PositionTag

public class SourcePositionTag extends PositionTag
{

    public SourcePositionTag(int i, int j)
    {
        super(i, j);
    }

    public String getName()
    {
        return "SourcePositionTag";
    }

    public static final String NAME = "SourcePositionTag";
}
