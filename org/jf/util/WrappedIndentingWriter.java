// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedIndentingWriter.java

package org.jf.util;

import com.google.common.collect.Lists;
import java.io.*;
import java.util.List;

// Referenced classes of package org.jf.util:
//            StringWrapper

public class WrappedIndentingWriter extends FilterWriter
{

    public WrappedIndentingWriter(Writer out, int maxIndent, int maxWidth)
    {
        super(out);
        currentIndent = 0;
        this.maxIndent = maxIndent;
        this.maxWidth = maxWidth;
    }

    private void writeIndent()
        throws IOException
    {
        for(int i = 0; i < getIndent(); i++)
            write(32);

    }

    private int getIndent()
    {
        if(currentIndent < 0)
            return 0;
        if(currentIndent > maxIndent)
            return maxIndent;
        else
            return currentIndent;
    }

    public void indent(int indent)
    {
        currentIndent += indent;
    }

    public void deindent(int indent)
    {
        currentIndent -= indent;
    }

    private void wrapLine()
        throws IOException
    {
        List wrapped = Lists.newArrayList(StringWrapper.wrapStringOnBreaks(line.toString(), maxWidth));
        out.write((String)wrapped.get(0), 0, ((String)wrapped.get(0)).length());
        out.write(10);
        line.replace(0, line.length(), "");
        writeIndent();
        for(int i = 1; i < wrapped.size(); i++)
        {
            if(i > 1)
                write(10);
            write((String)wrapped.get(i));
        }

    }

    public void write(int c)
        throws IOException
    {
        if(c == 10)
        {
            out.write(line.toString());
            out.write(c);
            line.replace(0, line.length(), "");
            writeIndent();
        } else
        {
            line.append((char)c);
            if(line.length() > maxWidth)
                wrapLine();
        }
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        for(int i = 0; i < len; i++)
            write(cbuf[i + off]);

    }

    public void write(String str, int off, int len)
        throws IOException
    {
        for(int i = 0; i < len; i++)
            write(str.charAt(i + off));

    }

    public void flush()
        throws IOException
    {
        out.write(line.toString());
        line.replace(0, line.length(), "");
    }

    private final int maxIndent;
    private final int maxWidth;
    private int currentIndent;
    private final StringBuilder line = new StringBuilder();
}
