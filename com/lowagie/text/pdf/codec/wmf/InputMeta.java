// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec.wmf;

import com.lowagie.text.Utilities;
import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;

public class InputMeta
{

    public InputMeta(InputStream inputstream)
    {
        in = inputstream;
    }

    public int readWord()
        throws IOException
    {
        length += 2;
        int i = in.read();
        if(i < 0)
            return 0;
        else
            return i + (in.read() << 8) & 0xffff;
    }

    public int readShort()
        throws IOException
    {
        int i = readWord();
        if(i > 32767)
            i -= 0x10000;
        return i;
    }

    public int readInt()
        throws IOException
    {
        length += 4;
        int i = in.read();
        if(i < 0)
        {
            return 0;
        } else
        {
            int j = in.read() << 8;
            int k = in.read() << 16;
            return i + j + k + (in.read() << 24);
        }
    }

    public int readByte()
        throws IOException
    {
        length++;
        return in.read() & 0xff;
    }

    public void skip(int i)
        throws IOException
    {
        length += i;
        Utilities.skip(in, i);
    }

    public int getLength()
    {
        return length;
    }

    public Color readColor()
        throws IOException
    {
        int i = readByte();
        int j = readByte();
        int k = readByte();
        readByte();
        return new Color(i, j, k);
    }

    InputStream in;
    int length;
}
