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
//            FormatResult, Overrun, CodeWriter, MaxLevels

abstract class Item
{

    protected Item()
    {
        min_widths = new HashMap();
        min_indents = new HashMap();
        min_pos_width = new HashMap();
        cb_init = false;
        next = null;
    }

    abstract FormatResult formatN(int i, int j, int k, int l, MaxLevels maxlevels, int i1, int j1)
        throws Overrun;

    abstract int sendOutput(PrintWriter printwriter, int i, int j, boolean flag, Item item)
        throws IOException;

    static FormatResult format(Item it, int lmargin, int pos, int rmargin, int fin, MaxLevels m, int minLevel, int minLevelUnified)
        throws Overrun
    {
        CodeWriter.format_calls++;
        if(it == null)
            if(pos > fin)
                throw Overrun.overrun(pos - fin, 2);
            else
                return new FormatResult(pos, minLevelUnified);
        int amount2 = (lmargin + getMinWidth(it, m)) - rmargin;
        if(amount2 > 0)
            throw Overrun.overrun(amount2, 1);
        int amount = (pos + getMinPosWidth(it, m)) - rmargin;
        if(amount > 0)
            throw Overrun.overrun(amount, 0);
        int amount3 = (lmargin + getMinIndent(it, m)) - fin;
        if(amount3 > 0)
            throw Overrun.overrun(amount3, 2);
        else
            return it.formatN(lmargin, pos, rmargin, fin, m, minLevel, minLevelUnified);
    }

    static int getMinWidth(Item it, MaxLevels m)
    {
        if(it == null)
            return -9999;
        if(it.min_widths.containsKey(m))
        {
            return ((Integer)it.min_widths.get(m)).intValue();
        } else
        {
            int p1 = it.selfMinWidth(m);
            int p2 = it.selfMinIndent(m);
            int p3 = p2 == -9999 ? -9999 : getMinPosWidth(it.next, m) + p2;
            int p4 = getMinWidth(it.next, m);
            int result = Math.max(Math.max(p1, p3), p4);
            it.min_widths.put(m, new Integer(result));
            return result;
        }
    }

    static int getMinPosWidth(Item it, MaxLevels m)
    {
        if(it == null)
            return 0;
        if(it.min_pos_width.containsKey(m))
            return ((Integer)it.min_pos_width.get(m)).intValue();
        int p1 = it.selfMinPosWidth(m);
        int result;
        if(it.next == null || it.selfContainsBreaks(m))
            result = p1;
        else
            result = p1 + getMinPosWidth(it.next, m);
        it.min_pos_width.put(m, new Integer(result));
        return result;
    }

    static int getMinIndent(Item it, MaxLevels m)
    {
        if(it == null)
            return -9999;
        if(it.min_indents.containsKey(m))
            return ((Integer)it.min_indents.get(m)).intValue();
        int p1 = it.selfMinIndent(m);
        if(it.next == null)
            return p1;
        int result;
        if(containsBreaks(it.next, m))
            result = getMinIndent(it.next, m);
        else
            result = getMinPosWidth(it.next, m);
        it.min_indents.put(m, new Integer(result));
        return result;
    }

    static boolean containsBreaks(Item it, MaxLevels m)
    {
        if(it == null)
            return false;
        if(it.cb_init)
            return it.contains_brks;
        if(it.selfContainsBreaks(m))
        {
            it.contains_brks = true;
            it.cb_init = true;
            return true;
        }
        if(it.next == null)
        {
            return false;
        } else
        {
            it.contains_brks = containsBreaks(it.next, m);
            it.cb_init = true;
            return it.contains_brks;
        }
    }

    public String summarize(String s)
    {
        if(s.length() <= 79)
            return s;
        else
            return s.substring(0, 76) + "...";
    }

    public String toString()
    {
        if(next == null)
            return summarize(selfToString());
        else
            return summarize(selfToString() + next.toString());
    }

    abstract String selfToString();

    abstract int selfMinIndent(MaxLevels maxlevels);

    abstract int selfMinWidth(MaxLevels maxlevels);

    abstract int selfMinPosWidth(MaxLevels maxlevels);

    abstract boolean selfContainsBreaks(MaxLevels maxlevels);

    Item next;
    static final int NO_WIDTH = -9999;
    Map min_widths;
    Map min_indents;
    Map min_pos_width;
    boolean contains_brks;
    boolean cb_init;
}
