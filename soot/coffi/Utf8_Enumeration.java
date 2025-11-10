// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utf8_Enumeration.java

package soot.coffi;

import java.util.Enumeration;

public class Utf8_Enumeration
    implements Enumeration
{

    public Utf8_Enumeration()
    {
    }

    public Utf8_Enumeration(byte b[])
    {
        bytes = b;
        curindex = 2;
        length = (short)(((bytes[0] & 0xff) << 8) + (bytes[1] & 0xff) + 2);
    }

    public void reset(byte b[])
    {
        bytes = b;
        curindex = 2;
        length = (short)(((bytes[0] & 0xff) << 8) + (bytes[1] & 0xff) + 2);
    }

    public boolean hasMoreElements()
    {
        return curindex < length;
    }

    public Object nextElement()
    {
        byte b = bytes[curindex++];
        if((b & 0xffffff80) == 0)
            c = b;
        else
        if((b & 0xffffffe0) == 192)
        {
            c = (b & 0x1f) << 6;
            b = bytes[curindex++];
            c |= b & 0x3f;
        } else
        {
            c = (b & 0xf) << 12;
            b = bytes[curindex++];
            c |= (b & 0x3f) << 6;
            b = bytes[curindex++];
            c |= b & 0x3f;
        }
        return this;
    }

    public int c;
    private short curindex;
    private short length;
    private byte bytes[];
}
