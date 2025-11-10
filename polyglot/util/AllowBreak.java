// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;

import java.io.IOException;
import java.io.PrintWriter;

// Referenced classes of package polyglot.util:
//            Item, MaxLevels, Overrun, FormatResult

class AllowBreak extends Item
{

    AllowBreak(int n_, int level_, String alt_, int altlen_, boolean u)
    {
        broken = false;
        indent = n_;
        alt = alt_;
        altlen = altlen_;
        level = level_;
        unified = u;
    }

    FormatResult formatN(int lmargin, int pos, int rmargin, int fin, MaxLevels m, int minLevel, int minLevelUnified)
        throws Overrun
    {
        if(!canLeaveUnbroken(minLevel, minLevelUnified))
            break MISSING_BLOCK_LABEL_104;
        broken = false;
        return format(next, lmargin, pos + altlen, rmargin, fin, new MaxLevels(Math.min(unified ? level - 1 : level, m.maxLevel), Math.min(level - 1, m.maxLevelInner)), minLevel, minLevelUnified);
        Overrun o;
        o;
        if(level > m.maxLevel)
            throw o;
        if(!canBreak(m))
            break MISSING_BLOCK_LABEL_169;
        broken = true;
        return format(next, lmargin, lmargin + indent, rmargin, fin, m, Math.max(level - 1, minLevel), Math.max(level, minLevelUnified));
        o;
        o.type = 1;
        throw o;
        throw new IllegalArgumentException("could not either break or not break");
    }

    int sendOutput(PrintWriter o, int lmargin, int pos, boolean success, Item last)
        throws IOException
    {
        if(broken || !success)
        {
            o.println();
            for(int i = 0; i < lmargin + indent; i++)
                o.print(" ");

            return lmargin + indent;
        } else
        {
            o.print(alt);
            return pos + altlen;
        }
    }

    boolean canBreak(MaxLevels m)
    {
        return level <= m.maxLevel;
    }

    boolean canLeaveUnbroken(int minLevel, int minLevelUnified)
    {
        return level > minLevelUnified || !unified && level > minLevel;
    }

    int selfMinIndent(MaxLevels m)
    {
        if(canBreak(m))
            return indent;
        else
            return -9999;
    }

    int selfMinPosWidth(MaxLevels m)
    {
        if(canBreak(m))
            return 0;
        else
            return altlen;
    }

    int selfMinWidth(MaxLevels m)
    {
        if(canBreak(m))
            return indent;
        else
            return -9999;
    }

    boolean selfContainsBreaks(MaxLevels m)
    {
        return canBreak(m);
    }

    String selfToString()
    {
        if(indent == 0)
            return " ";
        else
            return "^" + indent;
    }

    final int indent;
    final int level;
    final boolean unified;
    final String alt;
    final int altlen;
    boolean broken;
}
