// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSink.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.Iterator;

// Referenced classes of package com.google.common.io:
//            Closer, CharStreams

public abstract class CharSink
{

    protected CharSink()
    {
    }

    public abstract Writer openStream()
        throws IOException;

    public Writer openBufferedStream()
        throws IOException
    {
        Writer writer = openStream();
        return (writer instanceof BufferedWriter) ? (BufferedWriter)writer : new BufferedWriter(writer);
    }

    public void write(CharSequence charSequence)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(charSequence);
        closer = Closer.create();
        try
        {
            Writer out = (Writer)closer.register(openStream());
            out.append(charSequence);
            out.flush();
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        break MISSING_BLOCK_LABEL_54;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public void writeLines(Iterable lines)
        throws IOException
    {
        writeLines(lines, System.getProperty("line.separator"));
    }

    public void writeLines(Iterable lines, String lineSeparator)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(lines);
        Preconditions.checkNotNull(lineSeparator);
        closer = Closer.create();
        try
        {
            Writer out = (Writer)closer.register(openBufferedStream());
            CharSequence line;
            for(Iterator iterator = lines.iterator(); iterator.hasNext(); out.append(line).append(lineSeparator))
                line = (CharSequence)iterator.next();

            out.flush();
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        break MISSING_BLOCK_LABEL_102;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public long writeFrom(Readable readable)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(readable);
        closer = Closer.create();
        long l;
        try
        {
            Writer out = (Writer)closer.register(openStream());
            long written = CharStreams.copy(readable, out);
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
