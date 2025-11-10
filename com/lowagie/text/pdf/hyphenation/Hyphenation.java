// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.hyphenation;


public class Hyphenation
{

    Hyphenation(String s, int ai[])
    {
        word = s;
        hyphenPoints = ai;
        len = ai.length;
    }

    public int length()
    {
        return len;
    }

    public String getPreHyphenText(int i)
    {
        return word.substring(0, hyphenPoints[i]);
    }

    public String getPostHyphenText(int i)
    {
        return word.substring(hyphenPoints[i]);
    }

    public int[] getHyphenationPoints()
    {
        return hyphenPoints;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        int i = 0;
        for(int j = 0; j < len; j++)
        {
            stringbuffer.append(word.substring(i, hyphenPoints[j])).append('-');
            i = hyphenPoints[j];
        }

        stringbuffer.append(word.substring(i));
        return stringbuffer.toString();
    }

    private int hyphenPoints[];
    private String word;
    private int len;
}
