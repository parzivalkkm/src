// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceLnNamePosTag.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            SourceLnPosTag

public class SourceLnNamePosTag extends SourceLnPosTag
{

    public SourceLnNamePosTag(String fileName, int sline, int eline, int spos, int epos)
    {
        super(sline, eline, spos, epos);
        this.fileName = fileName;
    }

    public String getFileName()
    {
        return fileName;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append(" file: ").append(fileName).toString();
    }

    protected final String fileName;
}
