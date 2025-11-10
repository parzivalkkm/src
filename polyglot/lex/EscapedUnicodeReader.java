// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EscapedUnicodeReader.java

package polyglot.lex;

import java.io.*;

public class EscapedUnicodeReader extends FilterReader
{

    public EscapedUnicodeReader(Reader in)
    {
        super(in);
        pushback = -1;
        isEvenSlash = true;
    }

    public int read()
        throws IOException
    {
        int r = pushback != -1 ? pushback : in.read();
        pushback = -1;
        if(r != 92)
        {
            isEvenSlash = true;
            return r;
        }
        if(!isEvenSlash)
        {
            isEvenSlash = true;
            return r;
        }
        pushback = in.read();
        if(pushback != 117)
        {
            isEvenSlash = false;
            return 92;
        }
        pushback = -1;
        while((r = in.read()) == 117) ;
        int val = 0;
        for(int i = 0; i < 4;)
        {
            int d = Character.digit((char)r, 16);
            if(r < 0 || d < 0)
                throw new Error("Invalid unicode escape character.");
            val = val * 16 + d;
            i++;
            r = in.read();
        }

        pushback = r;
        isEvenSlash = true;
        return val;
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        for(int i = 0; i < len; i++)
        {
            int c = read();
            if(c == -1)
                return i != 0 ? i : -1;
            cbuf[i + off] = (char)c;
        }

        return len;
    }

    public boolean markSupported()
    {
        return false;
    }

    public boolean ready()
        throws IOException
    {
        if(pushback != -1)
            return true;
        else
            return in.ready();
    }

    int pushback;
    boolean isEvenSlash;
}
