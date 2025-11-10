// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCharacterFilterReader.java

package org.apache.commons.io.input;

import java.io.*;

public abstract class AbstractCharacterFilterReader extends FilterReader
{

    protected AbstractCharacterFilterReader(Reader reader)
    {
        super(reader);
    }

    public int read()
        throws IOException
    {
        int ch;
        do
            ch = in.read();
        while(filter(ch));
        return ch;
    }

    protected abstract boolean filter(int i);

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        int read = super.read(cbuf, off, len);
        if(read == -1)
            return -1;
        int pos = off - 1;
        for(int readPos = off; readPos < off + read; readPos++)
            if(!filter(read) && ++pos < readPos)
                cbuf[pos] = cbuf[readPos];

        return (pos - off) + 1;
    }
}
