// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

// Referenced classes of package polyglot.util:
//            Item, TextItem, MaxLevels, Overrun, 
//            FormatResult

class BlockItem extends Item
{

    BlockItem(BlockItem parent_, int indent_)
    {
        containsBreaks = new HashMap();
        parent = parent_;
        first = last = null;
        indent = indent_;
    }

    void add(Item it)
    {
        if(first == null)
        {
            first = it;
        } else
        {
            if((it instanceof TextItem) && (last instanceof TextItem))
            {
                TextItem lasts = (TextItem)last;
                lasts.appendTextItem((TextItem)it);
                return;
            }
            last.next = it;
        }
        last = it;
    }

    FormatResult formatN(int lmargin, int pos, int rmargin, int fin, MaxLevels m, int minLevel, int minLevelUnified)
        throws Overrun
    {
        int childfin;
        childfin = fin;
        if(childfin + getMinPosWidth(next, m) > rmargin)
            childfin = rmargin - getMinPosWidth(next, m);
_L2:
        FormatResult fr;
        int minLevel2;
        int minLevelU2;
        fr = format(first, pos + indent, pos, rmargin, childfin, new MaxLevels(m.maxLevelInner, m.maxLevelInner), 0, 0);
        minLevel2 = Math.max(minLevel, fr.minLevel);
        minLevelU2 = Math.max(minLevelUnified, fr.minLevel);
        return format(next, lmargin, fr.pos, rmargin, fin, m, minLevel2, minLevelU2);
        Overrun o;
        o;
        if(o.type == 1)
        {
            o.type = 2;
            throw o;
        }
        childfin -= o.amount;
        if(true) goto _L2; else goto _L1
_L1:
    }

    int sendOutput(PrintWriter o, int lmargin, int pos, boolean success, Item last)
        throws IOException
    {
        Item it = first;
        lmargin = pos + indent;
        for(; it != null; it = it.next)
        {
            pos = it.sendOutput(o, lmargin, pos, success, last);
            if(last != null && it == last)
                throw new IOException();
        }

        return pos;
    }

    int selfMinWidth(MaxLevels m)
    {
        return getMinWidth(first, new MaxLevels(m.maxLevelInner, m.maxLevelInner));
    }

    int selfMinPosWidth(MaxLevels m)
    {
        return getMinPosWidth(first, new MaxLevels(m.maxLevelInner, m.maxLevelInner));
    }

    int selfMinIndent(MaxLevels m)
    {
        return getMinIndent(first, new MaxLevels(m.maxLevelInner, m.maxLevelInner));
    }

    boolean selfContainsBreaks(MaxLevels m)
    {
        if(containsBreaks.containsKey(m))
        {
            return containsBreaks.get(m) != null;
        } else
        {
            boolean result = containsBreaks(first, new MaxLevels(m.maxLevelInner, m.maxLevelInner));
            containsBreaks.put(m, result ? ((Object) (m)) : null);
            return result;
        }
    }

    String selfToString()
    {
        if(indent == 0)
            return "[" + first + "]";
        else
            return "[" + indent + first + "]";
    }

    BlockItem parent;
    Item first;
    Item last;
    int indent;
    Map containsBreaks;
}
