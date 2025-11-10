// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package ppg.util:
//            Item, Overrun

class StringItem extends Item
{

    StringItem(String s_)
    {
        s = s_;
    }

    int formatN(int lmargin, int pos, int rmargin, int fin, boolean can_break, boolean nofail)
        throws Overrun
    {
        return format(next, lmargin, pos + s.length(), rmargin, fin, can_break, nofail);
    }

    int sendOutput(Writer o, int lm, int pos)
        throws IOException
    {
        o.write(s);
        return pos + s.length();
    }

    void appendString(String s)
    {
        this.s = this.s + s;
    }

    String s;
}
