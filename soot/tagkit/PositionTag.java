// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PositionTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class PositionTag
    implements Tag
{

    public PositionTag(int start, int end)
    {
        startOffset = start;
        endOffset = end;
    }

    public int getEndOffset()
    {
        return endOffset;
    }

    public int getStartOffset()
    {
        return startOffset;
    }

    public String getName()
    {
        return "PositionTag";
    }

    public byte[] getValue()
    {
        return new byte[2];
    }

    public String toString()
    {
        return (new StringBuilder()).append("Jimple pos tag: spos: ").append(startOffset).append(" epos: ").append(endOffset).toString();
    }

    public static final String NAME = "PositionTag";
    private final int endOffset;
    private final int startOffset;
}
