// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProxyCollectionWriter.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.output:
//            FilterCollectionWriter

public class ProxyCollectionWriter extends FilterCollectionWriter
{

    public ProxyCollectionWriter(Collection writers)
    {
        super(writers);
    }

    public transient ProxyCollectionWriter(Writer writers[])
    {
        super(writers);
    }

    protected void afterWrite(int i)
        throws IOException
    {
    }

    public Writer append(char c)
        throws IOException
    {
        try
        {
            beforeWrite(1);
            super.append(c);
            afterWrite(1);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
        return this;
    }

    public Writer append(CharSequence csq)
        throws IOException
    {
        try
        {
            int len = IOUtils.length(csq);
            beforeWrite(len);
            super.append(csq);
            afterWrite(len);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
        return this;
    }

    public Writer append(CharSequence csq, int start, int end)
        throws IOException
    {
        try
        {
            beforeWrite(end - start);
            super.append(csq, start, end);
            afterWrite(end - start);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
        return this;
    }

    protected void beforeWrite(int i)
        throws IOException
    {
    }

    public void close()
        throws IOException
    {
        try
        {
            super.close();
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    public void flush()
        throws IOException
    {
        try
        {
            super.flush();
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    protected void handleIOException(IOException e)
        throws IOException
    {
        throw e;
    }

    public void write(char cbuf[])
        throws IOException
    {
        try
        {
            int len = IOUtils.length(cbuf);
            beforeWrite(len);
            super.write(cbuf);
            afterWrite(len);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        try
        {
            beforeWrite(len);
            super.write(cbuf, off, len);
            afterWrite(len);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    public void write(int c)
        throws IOException
    {
        try
        {
            beforeWrite(1);
            super.write(c);
            afterWrite(1);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    public void write(String str)
        throws IOException
    {
        try
        {
            int len = IOUtils.length(str);
            beforeWrite(len);
            super.write(str);
            afterWrite(len);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
    }

    public void write(String str, int off, int len)
        throws IOException
    {
        try
        {
            beforeWrite(len);
            super.write(str, off, len);
            afterWrite(len);
        }
        catch(IOException e)
        {
            handleIOException(e);
        }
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
}
