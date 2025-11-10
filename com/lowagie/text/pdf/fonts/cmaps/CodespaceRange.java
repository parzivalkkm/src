// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.fonts.cmaps;


public class CodespaceRange
{

    public CodespaceRange()
    {
    }

    public byte[] getEnd()
    {
        return end;
    }

    public void setEnd(byte abyte0[])
    {
        end = abyte0;
    }

    public byte[] getStart()
    {
        return start;
    }

    public void setStart(byte abyte0[])
    {
        start = abyte0;
    }

    private byte start[];
    private byte end[];
}
