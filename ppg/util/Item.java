// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package ppg.util:
//            Overrun

abstract class Item
{

    protected Item()
    {
        next = null;
    }

    abstract int formatN(int i, int j, int k, int l, boolean flag, boolean flag1)
        throws Overrun;

    abstract int sendOutput(Writer writer, int i, int j)
        throws IOException;

    void free()
    {
        if(next != null)
        {
            next.free();
            next = null;
        }
    }

    static int format(Item it, int lmargin, int pos, int rmargin, int fin, boolean can_break, boolean nofail)
        throws Overrun
    {
        if(!nofail && pos > rmargin)
            throw new Overrun(pos - rmargin);
        if(it == null)
        {
            if(!nofail && pos > fin)
                throw new Overrun(pos - fin);
            else
                return pos;
        } else
        {
            return it.formatN(lmargin, pos, rmargin, fin, can_break, nofail);
        }
    }

    Item next;
}
