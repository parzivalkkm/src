// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EscapedWriter.java

package soot.util;

import java.io.*;

public class EscapedWriter extends FilterWriter
{

    public EscapedWriter(Writer fos)
    {
        super(fos);
        cr = lineSeparator.charAt(0);
        lf = lineSeparator.length() != 2 ? -1 : ((int) (lineSeparator.charAt(1)));
    }

    public void print(int ch)
        throws IOException
    {
        write(ch);
        throw new RuntimeException();
    }

    public void write(String s, int off, int len)
        throws IOException
    {
        for(int i = off; i < off + len; i++)
            write(s.charAt(i));

    }

    public void write(int ch)
        throws IOException
    {
        if(ch >= 32 && ch <= 126 || ch == cr || ch == lf || ch == 32)
        {
            super.write(ch);
            return;
        }
        mini.setLength(0);
        mini.append(Integer.toHexString(ch));
        for(; mini.length() < 4; mini.insert(0, "0"));
        mini.insert(0, "\\u");
        for(int i = 0; i < mini.length(); i++)
            super.write(mini.charAt(i));

    }

    public final String lineSeparator = System.getProperty("line.separator");
    private final int cr;
    private final int lf;
    private final StringBuffer mini = new StringBuffer();
}
