// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;

import java.io.*;

// Referenced classes of package polyglot.util:
//            Item, Overrun, MaxLevels, FormatResult

class TextItem extends Item
{

    TextItem(String s_, int length_)
    {
        s = s_;
        length = length_;
    }

    FormatResult formatN(int lmargin, int pos, int rmargin, int fin, MaxLevels m, int minLevel, int minLevelUnified)
        throws Overrun
    {
        return format(next, lmargin, pos + length, rmargin, fin, m, minLevel, minLevelUnified);
    }

    int sendOutput(PrintWriter o, int lm, int pos, boolean success, Item last)
        throws IOException
    {
        o.write(s);
        return pos + length;
    }

    boolean selfContainsBreaks(MaxLevels m)
    {
        return false;
    }

    int selfMinIndent(MaxLevels m)
    {
        return -9999;
    }

    int selfMinWidth(MaxLevels m)
    {
        return -9999;
    }

    int selfMinPosWidth(MaxLevels m)
    {
        return length;
    }

    String selfToString()
    {
        StringWriter sw = new StringWriter();
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c == ' ')
                sw.write("\\ ");
            else
                sw.write(c);
        }

        return sw.toString();
    }

    public void appendTextItem(TextItem item)
    {
        s += item.s;
        length += item.length;
    }

    String s;
    int length;
}
