// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiReader.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

// Referenced classes of package com.google.common.io:
//            CharSource

class MultiReader extends Reader
{

    MultiReader(Iterator readers)
        throws IOException
    {
        it = readers;
        advance();
    }

    private void advance()
        throws IOException
    {
        close();
        if(it.hasNext())
            current = ((CharSource)it.next()).openStream();
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        if(current == null)
            return -1;
        int result = current.read(cbuf, off, len);
        if(result == -1)
        {
            advance();
            return read(cbuf, off, len);
        } else
        {
            return result;
        }
    }

    public long skip(long n)
        throws IOException
    {
        Preconditions.checkArgument(n >= 0L, "n is negative");
        if(n > 0L)
            while(current != null) 
            {
                long result = current.skip(n);
                if(result > 0L)
                    return result;
                advance();
            }
        return 0L;
    }

    public boolean ready()
        throws IOException
    {
        return current != null && current.ready();
    }

    public void close()
        throws IOException
    {
        if(current == null)
            break MISSING_BLOCK_LABEL_30;
        current.close();
        current = null;
        break MISSING_BLOCK_LABEL_30;
        Exception exception;
        exception;
        current = null;
        throw exception;
    }

    private final Iterator it;
    private Reader current;
}
