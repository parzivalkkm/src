// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteSink.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.io:
//            Closer, ByteStreams, CharSink

public abstract class ByteSink
{
    private final class AsCharSink extends CharSink
    {

        public Writer openStream()
            throws IOException
        {
            return new OutputStreamWriter(ByteSink.this.openStream(), charset);
        }

        public String toString()
        {
            return (new StringBuilder()).append(Object.this.toString()).append(".asCharSink(").append(charset).append(")").toString();
        }

        private final Charset charset;
        final ByteSink this$0;

        private AsCharSink(Charset charset)
        {
            this$0 = ByteSink.this;
            super();
            this.charset = (Charset)Preconditions.checkNotNull(charset);
        }

    }


    protected ByteSink()
    {
    }

    public CharSink asCharSink(Charset charset)
    {
        return new AsCharSink(charset);
    }

    public abstract OutputStream openStream()
        throws IOException;

    public OutputStream openBufferedStream()
        throws IOException
    {
        OutputStream out = openStream();
        return (out instanceof BufferedOutputStream) ? (BufferedOutputStream)out : new BufferedOutputStream(out);
    }

    public void write(byte bytes[])
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(bytes);
        closer = Closer.create();
        try
        {
            OutputStream out = (OutputStream)closer.register(openStream());
            out.write(bytes);
            out.flush();
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        break MISSING_BLOCK_LABEL_53;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public long writeFrom(InputStream input)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(input);
        closer = Closer.create();
        long l;
        try
        {
            OutputStream out = (OutputStream)closer.register(openStream());
            long written = ByteStreams.copy(input, out);
            out.flush();
            l = written;
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return l;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }
}
