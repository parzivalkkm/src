// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package ppg.util:
//            AllowBreak, Overrun

class Newline extends AllowBreak
{

    Newline(int n_)
    {
        super(n_, "");
    }

    int formatN(int lmargin, int pos, int rmargin, int fin, boolean can_break, boolean nofail)
        throws Overrun
    {
        broken = true;
        if(!can_break)
            throw new Overrun(1);
        else
            return format(next, lmargin, lmargin + indent, rmargin, fin, can_break, nofail);
    }

    int sendOutput(Writer o, int lmargin, int pos)
        throws IOException
    {
        o.write("\r\n");
        for(int i = 0; i < lmargin + indent; i++)
            o.write(" ");

        return lmargin + indent;
    }
}
