// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndentingWriter.java

package org.jf.util;

import java.io.IOException;
import java.io.Writer;

public class IndentingWriter extends Writer
{

    public IndentingWriter(Writer writer)
    {
        indentLevel = 0;
        beginningOfLine = true;
        this.writer = writer;
    }

    protected void writeIndent()
        throws IOException
    {
        for(int i = 0; i < indentLevel; i++)
            writer.write(32);

    }

    public void write(int chr)
        throws IOException
    {
        if(chr == 10)
        {
            writer.write(newLine);
            beginningOfLine = true;
        } else
        {
            if(beginningOfLine)
                writeIndent();
            beginningOfLine = false;
            writer.write(chr);
        }
    }

    private void writeLine(char chars[], int start, int len)
        throws IOException
    {
        if(beginningOfLine && len > 0)
        {
            writeIndent();
            beginningOfLine = false;
        }
        writer.write(chars, start, len);
    }

    private void writeLine(String str, int start, int len)
        throws IOException
    {
        if(beginningOfLine && len > 0)
        {
            writeIndent();
            beginningOfLine = false;
        }
        writer.write(str, start, len);
    }

    public void write(char chars[])
        throws IOException
    {
        write(chars, 0, chars.length);
    }

    public void write(char chars[], int start, int len)
        throws IOException
    {
        int end = start + len;
        int pos;
        for(pos = start; pos < end;)
            if(chars[pos] == '\n')
            {
                writeLine(chars, start, pos - start);
                writer.write(newLine);
                beginningOfLine = true;
                start = ++pos;
            } else
            {
                pos++;
            }

        writeLine(chars, start, pos - start);
    }

    public void write(String s)
        throws IOException
    {
        write(s, 0, s.length());
    }

    public void write(String str, int start, int len)
        throws IOException
    {
        int end = start + len;
        for(int pos = start; pos < end;)
        {
            pos = str.indexOf('\n', start);
            if(pos == -1 || pos >= end)
            {
                writeLine(str, start, end - start);
                return;
            }
            writeLine(str, start, pos - start);
            writer.write(newLine);
            beginningOfLine = true;
            start = pos + 1;
        }

    }

    public Writer append(CharSequence charSequence)
        throws IOException
    {
        write(charSequence.toString());
        return this;
    }

    public Writer append(CharSequence charSequence, int start, int len)
        throws IOException
    {
        write(charSequence.subSequence(start, len).toString());
        return this;
    }

    public Writer append(char c)
        throws IOException
    {
        write(c);
        return this;
    }

    public void flush()
        throws IOException
    {
        writer.flush();
    }

    public void close()
        throws IOException
    {
        writer.close();
    }

    public void indent(int indentAmount)
    {
        indentLevel += indentAmount;
        if(indentLevel < 0)
            indentLevel = 0;
    }

    public void deindent(int indentAmount)
    {
        indentLevel -= indentAmount;
        if(indentLevel < 0)
            indentLevel = 0;
    }

    public volatile Appendable append(char c)
        throws IOException
    {
        return append(c);
    }

    public volatile Appendable append(CharSequence charsequence, int i, int j)
        throws IOException
    {
        return append(charsequence, i, j);
    }

    public volatile Appendable append(CharSequence charsequence)
        throws IOException
    {
        return append(charsequence);
    }

    protected final Writer writer;
    protected final char buffer[] = new char[24];
    protected int indentLevel;
    private boolean beginningOfLine;
    private static final String newLine = System.getProperty("line.separator");

}
