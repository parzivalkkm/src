// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharStreams.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package com.google.common.io:
//            LineReader, AppendableWriter, LineProcessor

public final class CharStreams
{
    private static final class NullWriter extends Writer
    {

        public void write(int i)
        {
        }

        public void write(char cbuf[])
        {
            Preconditions.checkNotNull(cbuf);
        }

        public void write(char cbuf[], int off, int len)
        {
            Preconditions.checkPositionIndexes(off, off + len, cbuf.length);
        }

        public void write(String str)
        {
            Preconditions.checkNotNull(str);
        }

        public void write(String str, int off, int len)
        {
            Preconditions.checkPositionIndexes(off, off + len, str.length());
        }

        public Writer append(CharSequence csq)
        {
            Preconditions.checkNotNull(csq);
            return this;
        }

        public Writer append(CharSequence csq, int start, int end)
        {
            Preconditions.checkPositionIndexes(start, end, csq.length());
            return this;
        }

        public Writer append(char c)
        {
            return this;
        }

        public void flush()
        {
        }

        public void close()
        {
        }

        public String toString()
        {
            return "CharStreams.nullWriter()";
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

        private static final NullWriter INSTANCE = new NullWriter();



        private NullWriter()
        {
        }
    }


    static CharBuffer createBuffer()
    {
        return CharBuffer.allocate(2048);
    }

    private CharStreams()
    {
    }

    public static long copy(Readable from, Appendable to)
        throws IOException
    {
        if(from instanceof Reader)
            if(to instanceof StringBuilder)
                return copyReaderToBuilder((Reader)from, (StringBuilder)to);
            else
                return copyReaderToWriter((Reader)from, asWriter(to));
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        long total = 0L;
        for(CharBuffer buf = createBuffer(); from.read(buf) != -1; buf.clear())
        {
            buf.flip();
            to.append(buf);
            total += buf.remaining();
        }

        return total;
    }

    static long copyReaderToBuilder(Reader from, StringBuilder to)
        throws IOException
    {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        char buf[] = new char[2048];
        int nRead;
        long total;
        for(total = 0L; (nRead = from.read(buf)) != -1; total += nRead)
            to.append(buf, 0, nRead);

        return total;
    }

    static long copyReaderToWriter(Reader from, Writer to)
        throws IOException
    {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        char buf[] = new char[2048];
        int nRead;
        long total;
        for(total = 0L; (nRead = from.read(buf)) != -1; total += nRead)
            to.write(buf, 0, nRead);

        return total;
    }

    public static String toString(Readable r)
        throws IOException
    {
        return toStringBuilder(r).toString();
    }

    private static StringBuilder toStringBuilder(Readable r)
        throws IOException
    {
        StringBuilder sb = new StringBuilder();
        if(r instanceof Reader)
            copyReaderToBuilder((Reader)r, sb);
        else
            copy(r, sb);
        return sb;
    }

    public static List readLines(Readable r)
        throws IOException
    {
        List result = new ArrayList();
        LineReader lineReader = new LineReader(r);
        String line;
        while((line = lineReader.readLine()) != null) 
            result.add(line);
        return result;
    }

    public static Object readLines(Readable readable, LineProcessor processor)
        throws IOException
    {
        Preconditions.checkNotNull(readable);
        Preconditions.checkNotNull(processor);
        LineReader lineReader = new LineReader(readable);
        String line;
        while((line = lineReader.readLine()) != null && processor.processLine(line)) ;
        return processor.getResult();
    }

    public static long exhaust(Readable readable)
        throws IOException
    {
        long total = 0L;
        CharBuffer buf = createBuffer();
        long read;
        while((read = readable.read(buf)) != -1L) 
        {
            total += read;
            buf.clear();
        }
        return total;
    }

    public static void skipFully(Reader reader, long n)
        throws IOException
    {
        Preconditions.checkNotNull(reader);
        long amt;
        for(; n > 0L; n -= amt)
        {
            amt = reader.skip(n);
            if(amt == 0L)
                throw new EOFException();
        }

    }

    public static Writer nullWriter()
    {
        return NullWriter.INSTANCE;
    }

    public static Writer asWriter(Appendable target)
    {
        if(target instanceof Writer)
            return (Writer)target;
        else
            return new AppendableWriter(target);
    }

    private static final int DEFAULT_BUF_SIZE = 2048;
}
