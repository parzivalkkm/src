// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package ppg.util;

import java.io.*;

// Referenced classes of package ppg.util:
//            Block, StringItem, AllowBreak, Newline, 
//            Overrun, Item

public class CodeWriter
{

    public CodeWriter(OutputStream o, int width_)
    {
        output = new OutputStreamWriter(o);
        width = width_;
        current = input = new Block(null, 0);
    }

    public CodeWriter(Writer w, int width_)
    {
        output = w;
        width = width_;
        current = input = new Block(null, 0);
    }

    public void write(String s)
    {
        if(s.length() > 0)
            current.add(new StringItem(s));
    }

    public void newline()
    {
        newline(0);
    }

    public void begin(int n)
    {
        Block b = new Block(current, n);
        current.add(b);
        current = b;
    }

    public void end()
    {
        current = current.parent;
        if(current == null)
            throw new RuntimeException();
        else
            return;
    }

    public void allowBreak(int n)
    {
        current.add(new AllowBreak(n, " "));
    }

    public void allowBreak(int n, String alt)
    {
        current.add(new AllowBreak(n, alt));
    }

    public void newline(int n)
    {
        current.add(new Newline(n));
    }

    public boolean flush()
        throws IOException
    {
        boolean success = true;
        try
        {
            Item.format(input, 0, 0, width, width, true, true);
        }
        catch(Overrun o)
        {
            success = false;
        }
        input.sendOutput(output, 0, 0);
        output.flush();
        input.free();
        current = input = new Block(null, 0);
        return success;
    }

    Block input;
    Block current;
    Writer output;
    int width;
}
