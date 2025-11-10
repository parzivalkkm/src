// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package ppg.util:
//            Item, StringItem, Overrun, AllowBreak

class Block extends Item
{

    Block(Block parent_, int indent_)
    {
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
            if((it instanceof StringItem) && (last instanceof StringItem))
            {
                StringItem lasts = (StringItem)last;
                lasts.appendString(((StringItem)it).s);
                return;
            }
            last.next = it;
        }
        last = it;
    }

    int formatN(int lmargin, int pos, int rmargin, int fin, boolean can_break, boolean nofail)
        throws Overrun
    {
        int this_fin;
        boolean this_nofail;
        boolean this_break;
        this_fin = rmargin;
        this_nofail = false;
        this_break = false;
_L2:
        int next_pos;
        Overrun o;
        try
        {
            next_pos = format(first, pos + indent, pos, rmargin, this_fin, this_break, this_nofail && this_break);
        }
        // Misplaced declaration of an exception variable
        catch(Overrun o)
        {
            if(!can_break)
                throw o;
            if(!this_break)
                this_break = true;
            else
            if(nofail)
                this_nofail = true;
            else
                throw o;
            continue; /* Loop/switch isn't completed */
        }
        return format(next, lmargin, next_pos, rmargin, fin, can_break, nofail);
        o;
        if(!can_break)
            throw o;
        if(next instanceof AllowBreak)
            throw o;
        this_break = true;
        if(next_pos > this_fin)
            next_pos = this_fin;
        this_fin = next_pos - o.amount;
        if(true) goto _L2; else goto _L1
_L1:
    }

    int sendOutput(Writer o, int lmargin, int pos)
        throws IOException
    {
        Item it = first;
        lmargin = pos + indent;
        for(; it != null; it = it.next)
            pos = it.sendOutput(o, lmargin, pos);

        return pos;
    }

    void free()
    {
        super.free();
        parent = null;
        if(first != null)
            first.free();
        last = null;
    }

    Block parent;
    Item first;
    Item last;
    int indent;
}
