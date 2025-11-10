// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;

import java.io.Serializable;

public class Hyphen
    implements Serializable
{

    Hyphen(String s, String s1, String s2)
    {
        preBreak = s;
        noBreak = s1;
        postBreak = s2;
    }

    Hyphen(String s)
    {
        preBreak = s;
        noBreak = null;
        postBreak = null;
    }

    public String toString()
    {
        if(noBreak == null && postBreak == null && preBreak != null && preBreak.equals("-"))
        {
            return "-";
        } else
        {
            StringBuffer stringbuffer = new StringBuffer("{");
            stringbuffer.append(preBreak);
            stringbuffer.append("}{");
            stringbuffer.append(postBreak);
            stringbuffer.append("}{");
            stringbuffer.append(noBreak);
            stringbuffer.append('}');
            return stringbuffer.toString();
        }
    }

    private static final long serialVersionUID = 0x959c67a2abeaf049L;
    public String preBreak;
    public String noBreak;
    public String postBreak;
}
