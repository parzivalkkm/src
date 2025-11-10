// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Encoded.java

package com.sun.xml.bind.v2.runtime.output;

import java.io.IOException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.output:
//            UTF8XmlOutput

public final class Encoded
{

    public Encoded()
    {
    }

    public Encoded(String text)
    {
        set(text);
    }

    public void ensureSize(int size)
    {
        if(buf == null || buf.length < size)
            buf = new byte[size];
    }

    public final void set(String text)
    {
        int length = text.length();
        ensureSize(length * 3 + 1);
        int ptr = 0;
        for(int i = 0; i < length; i++)
        {
            char chr = text.charAt(i);
            if(chr > '\177')
            {
                if(chr > '\u07FF')
                {
                    if('\uD800' <= chr && chr <= '\uDFFF')
                    {
                        int uc = ((chr & 0x3ff) << 10 | text.charAt(++i) & 0x3ff) + 0x10000;
                        buf[ptr++] = (byte)(0xf0 | uc >> 18);
                        buf[ptr++] = (byte)(0x80 | uc >> 12 & 0x3f);
                        buf[ptr++] = (byte)(0x80 | uc >> 6 & 0x3f);
                        buf[ptr++] = (byte)(128 + (uc & 0x3f));
                        continue;
                    }
                    buf[ptr++] = (byte)(224 + (chr >> 12));
                    buf[ptr++] = (byte)(128 + (chr >> 6 & 0x3f));
                } else
                {
                    buf[ptr++] = (byte)(192 + (chr >> 6));
                }
                buf[ptr++] = (byte)(128 + (chr & 0x3f));
            } else
            {
                buf[ptr++] = (byte)chr;
            }
        }

        len = ptr;
    }

    public final void setEscape(String text, boolean isAttribute)
    {
        int length = text.length();
        ensureSize(length * 6 + 1);
        int ptr = 0;
        for(int i = 0; i < length; i++)
        {
            char chr = text.charAt(i);
            int ptr1 = ptr;
            byte ent[];
            if(chr > '\177')
            {
                if(chr > '\u07FF')
                {
                    if('\uD800' <= chr && chr <= '\uDFFF')
                    {
                        int uc = ((chr & 0x3ff) << 10 | text.charAt(++i) & 0x3ff) + 0x10000;
                        buf[ptr++] = (byte)(0xf0 | uc >> 18);
                        buf[ptr++] = (byte)(0x80 | uc >> 12 & 0x3f);
                        buf[ptr++] = (byte)(0x80 | uc >> 6 & 0x3f);
                        buf[ptr++] = (byte)(128 + (uc & 0x3f));
                        continue;
                    }
                    buf[ptr1++] = (byte)(224 + (chr >> 12));
                    buf[ptr1++] = (byte)(128 + (chr >> 6 & 0x3f));
                } else
                {
                    buf[ptr1++] = (byte)(192 + (chr >> 6));
                }
                buf[ptr1++] = (byte)(128 + (chr & 0x3f));
            } else
            if((ent = attributeEntities[chr]) != null)
            {
                if(isAttribute || entities[chr] != null)
                    ptr1 = writeEntity(ent, ptr1);
                else
                    buf[ptr1++] = (byte)chr;
            } else
            {
                buf[ptr1++] = (byte)chr;
            }
            ptr = ptr1;
        }

        len = ptr;
    }

    private int writeEntity(byte entity[], int ptr)
    {
        System.arraycopy(entity, 0, buf, ptr, entity.length);
        return ptr + entity.length;
    }

    public final void write(UTF8XmlOutput out)
        throws IOException
    {
        out.write(buf, 0, len);
    }

    public void append(char b)
    {
        buf[len++] = (byte)b;
    }

    public void compact()
    {
        byte b[] = new byte[len];
        System.arraycopy(buf, 0, b, 0, len);
        buf = b;
    }

    private static void add(char c, String s, boolean attOnly)
    {
        byte image[] = UTF8XmlOutput.toBytes(s);
        attributeEntities[c] = image;
        if(!attOnly)
            entities[c] = image;
    }

    public byte buf[];
    public int len;
    private static final byte entities[][] = new byte[128][];
    private static final byte attributeEntities[][] = new byte[128][];

    static 
    {
        add('&', "&amp;", false);
        add('<', "&lt;", false);
        add('>', "&gt;", false);
        add('"', "&quot;", true);
        add('\t', "&#x9;", true);
        add('\r', "&#xD;", false);
        add('\n', "&#xA;", true);
    }
}
