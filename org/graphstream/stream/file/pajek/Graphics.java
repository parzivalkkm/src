// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PajekContext.java

package org.graphstream.stream.file.pajek;

import org.graphstream.util.parser.ParseException;
import org.graphstream.util.parser.Token;

abstract class Graphics
{

    Graphics()
    {
        graphics = new StringBuffer();
    }

    public abstract void addKey(String s, String s1, Token token)
        throws ParseException;

    public String getStyle()
    {
        return graphics.toString();
    }

    protected double getReal(String nb, Token tk)
        throws ParseException
    {
        try
        {
            return Double.parseDouble(nb);
        }
        catch(Exception e)
        {
            throw new ParseException(String.format("%d:%d: %s not a real", new Object[] {
                Integer.valueOf(tk.beginLine), Integer.valueOf(tk.beginColumn), nb
            }));
        }
    }

    protected int getInt(String nb, Token tk)
        throws ParseException
    {
        try
        {
            return Integer.parseInt(nb);
        }
        catch(Exception e)
        {
            throw new ParseException(String.format("%d:%d: %s not an integer", new Object[] {
                Integer.valueOf(tk.beginLine), Integer.valueOf(tk.beginColumn), nb
            }));
        }
    }

    protected StringBuffer graphics;
}
