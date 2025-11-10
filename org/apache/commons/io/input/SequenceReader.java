// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SequenceReader.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.*;
import org.apache.commons.io.IOUtils;

public class SequenceReader extends Reader
{

    public SequenceReader(Iterable readers)
    {
        this.readers = ((Iterable)Objects.requireNonNull(readers, "readers")).iterator();
        reader = nextReader();
    }

    public transient SequenceReader(Reader readers[])
    {
        this(((Iterable) (Arrays.asList(readers))));
    }

    public void close()
        throws IOException
    {
        readers = null;
        reader = null;
    }

    private Reader nextReader()
    {
        return readers.hasNext() ? (Reader)readers.next() : null;
    }

    public int read()
        throws IOException
    {
        int c = -1;
        do
        {
            if(reader == null)
                break;
            c = reader.read();
            if(c != -1)
                break;
            reader = nextReader();
        } while(true);
        return c;
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        Objects.requireNonNull(cbuf, "cbuf");
        if(len < 0 || off < 0 || off + len > cbuf.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Array Size=").append(cbuf.length).append(", offset=").append(off).append(", length=").append(len).toString());
        int count = 0;
label0:
        do
        {
            int readLen;
            do
            {
                if(reader == null)
                    break label0;
                readLen = reader.read(cbuf, off, len);
                if(readLen != -1)
                    break;
                reader = nextReader();
            } while(true);
            count += readLen;
            off += readLen;
            len -= readLen;
        } while(len > 0);
        if(count > 0)
            return count;
        else
            return -1;
    }

    private Reader reader;
    private Iterator readers;
}
