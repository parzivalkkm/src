// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package ppg.util:
//            Item, Overrun

class AllowBreak extends Item
{

    AllowBreak(int n_, String alt_)
    {
        broken = true;
        indent = n_;
        alt = alt_;
    }

    int formatN(int lmargin, int pos, int rmargin, int fin, boolean can_break, boolean nofail)
        throws Overrun
    {
        if(can_break)
        {
            pos = lmargin + indent;
            broken = true;
        } else
        {
            pos += alt.length();
            broken = false;
        }
        return format(next, lmargin, pos, rmargin, fin, can_break, nofail);
    }

    int sendOutput(Writer o, int lmargin, int pos)
        throws IOException
    {
        if(broken)
        {
            o.write("\r\n");
            for(int i = 0; i < lmargin + indent; i++)
                o.write(" ");

            return lmargin + indent;
        } else
        {
            o.write(alt);
            return pos + alt.length();
        }
    }

    int indent;
    boolean broken;
    String alt;
}
