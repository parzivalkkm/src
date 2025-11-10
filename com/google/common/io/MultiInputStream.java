// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiInputStream.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

// Referenced classes of package com.google.common.io:
//            ByteSource

final class MultiInputStream extends InputStream
{

    public MultiInputStream(Iterator it)
        throws IOException
    {
        this.it = (Iterator)Preconditions.checkNotNull(it);
        advance();
    }

    public void close()
        throws IOException
    {
        if(in == null)
            break MISSING_BLOCK_LABEL_30;
        in.close();
        in = null;
        break MISSING_BLOCK_LABEL_30;
        Exception exception;
        exception;
        in = null;
        throw exception;
    }

    private void advance()
        throws IOException
    {
        close();
        if(it.hasNext())
            in = ((ByteSource)it.next()).openStream();
    }

    public int available()
        throws IOException
    {
        if(in == null)
            return 0;
        else
            return in.available();
    }

    public boolean markSupported()
    {
        return false;
    }

    public int read()
        throws IOException
    {
        while(in != null) 
        {
            int result = in.read();
            if(result != -1)
                return result;
            advance();
        }
        return -1;
    }

    public int read(byte b[], int off, int len)
        throws IOException
    {
        while(in != null) 
        {
            int result = in.read(b, off, len);
            if(result != -1)
                return result;
            advance();
        }
        return -1;
    }

    public long skip(long n)
        throws IOException
    {
        if(in == null || n <= 0L)
            return 0L;
        long result = in.skip(n);
        if(result != 0L)
            return result;
        if(read() == -1)
            return 0L;
        else
            return 1L + in.skip(n - 1L);
    }

    private Iterator it;
    private InputStream in;
}
