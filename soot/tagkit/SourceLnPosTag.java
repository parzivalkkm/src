// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceLnPosTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            Tag

public class SourceLnPosTag
    implements Tag
{

    public SourceLnPosTag(int sline, int eline, int spos, int epos)
    {
        startLn = sline;
        endLn = eline;
        startPos = spos;
        endPos = epos;
    }

    public int startLn()
    {
        return startLn;
    }

    public int endLn()
    {
        return endLn;
    }

    public int startPos()
    {
        return startPos;
    }

    public int endPos()
    {
        return endPos;
    }

    public String getName()
    {
        return "SourceLnPosTag";
    }

    public byte[] getValue()
    {
        byte v[] = new byte[2];
        v[0] = (byte)(startLn / 256);
        v[1] = (byte)(startLn % 256);
        return v;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Source Line Pos Tag: ");
        sb.append("sline: ").append(startLn);
        sb.append(" eline: ").append(endLn);
        sb.append(" spos: ").append(startPos);
        sb.append(" epos: ").append(endPos);
        return sb.toString();
    }

    public static final String NAME = "SourceLnPosTag";
    private final int startLn;
    private final int endLn;
    private final int startPos;
    private final int endPos;
}
