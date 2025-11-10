// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeWriter.java

package polyglot.util;

import java.io.*;

// Referenced classes of package polyglot.util:
//            BlockItem, TextItem, AllowBreak, MaxLevels, 
//            Overrun, Item

public class CodeWriter
{

    public CodeWriter(OutputStream o, int width_)
    {
        output = new PrintWriter(new OutputStreamWriter(o));
        width = width_;
        current = input = new BlockItem(null, 0);
    }

    public CodeWriter(PrintWriter o, int width_)
    {
        output = o;
        width = width_;
        current = input = new BlockItem(null, 0);
    }

    public CodeWriter(Writer o, int width_)
    {
        output = new PrintWriter(o);
        width = width_;
        current = input = new BlockItem(null, 0);
    }

    public void write(String s)
    {
        if(s.length() > 0)
            write(s, s.length());
    }

    public void write(String s, int length)
    {
        current.add(new TextItem(s, length));
    }

    public void begin(int n)
    {
        BlockItem b = new BlockItem(current, n);
        current.add(b);
        current = b;
    }

    public void end()
    {
        current = current.parent;
    }

    public void allowBreak(int n, int level, String alt, int altlen)
    {
        current.add(new AllowBreak(n, level, alt, altlen, false));
    }

    public void unifiedBreak(int n, int level, String alt, int altlen)
    {
        current.add(new AllowBreak(n, level, alt, altlen, true));
    }

    public void allowBreak(int n)
    {
        allowBreak(n, 1, " ", 1);
    }

    public void allowBreak(int n, String alt)
    {
        allowBreak(n, 1, alt, 1);
    }

    public void newline()
    {
        current.add(new AllowBreak(0, 0, "", 0, false));
    }

    public void newline(int n)
    {
        current.add(new AllowBreak(n, 0, "", 0, false));
    }

    public boolean flush()
        throws IOException
    {
        return flush(true);
    }

    public boolean flush(boolean format)
        throws IOException
    {
        boolean success = true;
        format_calls = 0;
        if(format)
            try
            {
                top = input;
                Item.format(input, 0, 0, width, width, new MaxLevels(0x7fffffff, 0x7fffffff), 0, 0);
            }
            catch(Overrun o)
            {
                success = false;
            }
        else
            success = false;
        input.sendOutput(output, 0, 0, success, null);
        output.flush();
        current = input = new BlockItem(null, 0);
        return success;
    }

    public String toString()
    {
        return input.toString();
    }

    BlockItem input;
    BlockItem current;
    static Item top;
    PrintWriter output;
    int width;
    static int format_calls = 0;
    public static final boolean debug = false;
    public static final boolean precompute = true;

}
