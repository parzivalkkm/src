// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unicode.java

package soot.JastAddJ;

import java.io.*;

public class Unicode extends FilterReader
{

    public Unicode(Reader in)
    {
        super(in);
        buffer = new char[1024];
        pos = 0;
        length = 0;
        lookahead = -1;
        numConsecutiveBackSlash = 0;
        try
        {
            next();
        }
        catch(IOException ioexception) { }
    }

    public Unicode(InputStream in)
    {
        this(((Reader) (new InputStreamReader(in))));
    }

    private void refill()
        throws IOException
    {
        if(pos >= length)
        {
            pos = 0;
            int i = in.read(buffer, 0, 1024);
            length = i == -1 ? 0 : i;
        }
    }

    private int next()
        throws IOException
    {
        int c = lookahead;
        refill();
        lookahead = pos < length ? ((int) (buffer[pos++])) : -1;
        return c;
    }

    public int read()
        throws IOException
    {
        int current = next();
        if(current != 92)
        {
            numConsecutiveBackSlash = 0;
            return current;
        }
        boolean isEven = (numConsecutiveBackSlash & 1) == 0;
        if(!isEven || lookahead != 117)
        {
            numConsecutiveBackSlash++;
            return current;
        }
        numConsecutiveBackSlash = 0;
        while(lookahead == 117) 
            next();
        int result = 0;
        for(int i = 0; i < 4; i++)
        {
            int c = next();
            int value = Character.digit((char)c, 16);
            if(value == -1)
                throw new Error("Invalid Unicode Escape");
            result <<= 4;
            result += value;
        }

        return result;
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        if(!ready())
            return -1;
        len += off;
        for(int i = off; i < len; i++)
        {
            while(pos < length && i < len - 1 && lookahead != 92) 
            {
                if(lookahead < 0)
                    return i - off;
                cbuf[i++] = (char)lookahead;
                lookahead = buffer[pos++];
                numConsecutiveBackSlash = 0;
            }
            int c = read();
            if(c < 0)
                return i - off;
            cbuf[i] = (char)c;
        }

        return len - off;
    }

    public boolean ready()
        throws IOException
    {
        return pos < length || super.ready();
    }

    private static final int SIZE = 1024;
    private char buffer[];
    private int pos;
    private int length;
    private int lookahead;
    private int numConsecutiveBackSlash;
}
