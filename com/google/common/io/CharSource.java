// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSource.java

package com.google.common.io;

import com.google.common.base.*;
import com.google.common.collect.*;
import java.io.*;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package com.google.common.io:
//            Closer, CharSink, LineProcessor, CharStreams, 
//            ByteSource, MultiReader, CharSequenceReader, ReaderInputStream

public abstract class CharSource
{
    private static final class ConcatenatedCharSource extends CharSource
    {

        public Reader openStream()
            throws IOException
        {
            return new MultiReader(sources.iterator());
        }

        public boolean isEmpty()
            throws IOException
        {
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                CharSource source = (CharSource)iterator.next();
                if(!source.isEmpty())
                    return false;
            }

            return true;
        }

        public Optional lengthIfKnown()
        {
            long result = 0L;
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                CharSource source = (CharSource)iterator.next();
                Optional lengthIfKnown = source.lengthIfKnown();
                if(!lengthIfKnown.isPresent())
                    return Optional.absent();
                result += ((Long)lengthIfKnown.get()).longValue();
            }

            return Optional.of(Long.valueOf(result));
        }

        public long length()
            throws IOException
        {
            long result = 0L;
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                CharSource source = (CharSource)iterator.next();
                result += source.length();
            }

            return result;
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharSource.concat(").append(sources).append(")").toString();
        }

        private final Iterable sources;

        ConcatenatedCharSource(Iterable sources)
        {
            this.sources = (Iterable)Preconditions.checkNotNull(sources);
        }
    }

    private static final class EmptyCharSource extends StringCharSource
    {

        public String toString()
        {
            return "CharSource.empty()";
        }

        private static final EmptyCharSource INSTANCE = new EmptyCharSource();



        private EmptyCharSource()
        {
            super("");
        }
    }

    private static class StringCharSource extends CharSequenceCharSource
    {

        public Reader openStream()
        {
            return new StringReader((String)seq);
        }

        public long copyTo(Appendable appendable)
            throws IOException
        {
            appendable.append(seq);
            return (long)seq.length();
        }

        public long copyTo(CharSink sink)
            throws IOException
        {
            Closer closer;
            Preconditions.checkNotNull(sink);
            closer = Closer.create();
            long l;
            try
            {
                Writer writer = (Writer)closer.register(sink.openStream());
                writer.write((String)seq);
                l = seq.length();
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

        protected StringCharSource(String seq)
        {
            super(seq);
        }
    }

    private static class CharSequenceCharSource extends CharSource
    {

        public Reader openStream()
        {
            return new CharSequenceReader(seq);
        }

        public String read()
        {
            return seq.toString();
        }

        public boolean isEmpty()
        {
            return seq.length() == 0;
        }

        public long length()
        {
            return (long)seq.length();
        }

        public Optional lengthIfKnown()
        {
            return Optional.of(Long.valueOf(seq.length()));
        }

        private Iterator linesIterator()
        {
            return new AbstractIterator() {

                protected String computeNext()
                {
                    if(lines.hasNext())
                    {
                        String next = (String)lines.next();
                        if(lines.hasNext() || !next.isEmpty())
                            return next;
                    }
                    return (String)endOfData();
                }

                protected volatile Object computeNext()
                {
                    return computeNext();
                }

                Iterator lines;
                final CharSequenceCharSource this$0;

                
                {
                    this.this$0 = CharSequenceCharSource.this;
                    super();
                    lines = CharSequenceCharSource.LINE_SPLITTER.split(seq).iterator();
                }
            }
;
        }

        public String readFirstLine()
        {
            Iterator lines = linesIterator();
            return lines.hasNext() ? (String)lines.next() : null;
        }

        public ImmutableList readLines()
        {
            return ImmutableList.copyOf(linesIterator());
        }

        public Object readLines(LineProcessor processor)
            throws IOException
        {
            for(Iterator lines = linesIterator(); lines.hasNext() && processor.processLine((String)lines.next()););
            return processor.getResult();
        }

        public String toString()
        {
            return (new StringBuilder()).append("CharSource.wrap(").append(Ascii.truncate(seq, 30, "...")).append(")").toString();
        }

        private static final Splitter LINE_SPLITTER = Splitter.onPattern("\r\n|\n|\r");
        protected final CharSequence seq;



        protected CharSequenceCharSource(CharSequence seq)
        {
            this.seq = (CharSequence)Preconditions.checkNotNull(seq);
        }
    }

    private final class AsByteSource extends ByteSource
    {

        public CharSource asCharSource(Charset charset)
        {
            if(charset.equals(this.charset))
                return CharSource.this;
            else
                return super.asCharSource(charset);
        }

        public InputStream openStream()
            throws IOException
        {
            return new ReaderInputStream(CharSource.this.openStream(), charset, 8192);
        }

        public String toString()
        {
            return (new StringBuilder()).append(Object.this.toString()).append(".asByteSource(").append(charset).append(")").toString();
        }

        final Charset charset;
        final CharSource this$0;

        AsByteSource(Charset charset)
        {
            this$0 = CharSource.this;
            super();
            this.charset = (Charset)Preconditions.checkNotNull(charset);
        }
    }


    protected CharSource()
    {
    }

    public ByteSource asByteSource(Charset charset)
    {
        return new AsByteSource(charset);
    }

    public abstract Reader openStream()
        throws IOException;

    public BufferedReader openBufferedStream()
        throws IOException
    {
        Reader reader = openStream();
        return (reader instanceof BufferedReader) ? (BufferedReader)reader : new BufferedReader(reader);
    }

    public Optional lengthIfKnown()
    {
        return Optional.absent();
    }

    public long length()
        throws IOException
    {
        Closer closer;
        Optional lengthIfKnown = lengthIfKnown();
        if(lengthIfKnown.isPresent())
            return ((Long)lengthIfKnown.get()).longValue();
        closer = Closer.create();
        long l;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            l = countBySkipping(reader);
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

    private long countBySkipping(Reader reader)
        throws IOException
    {
        long count;
        long read;
        for(count = 0L; (read = reader.skip(0x7fffffffffffffffL)) != 0L; count += read);
        return count;
    }

    public long copyTo(Appendable appendable)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(appendable);
        closer = Closer.create();
        long l;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            l = CharStreams.copy(reader, appendable);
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

    public long copyTo(CharSink sink)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(sink);
        closer = Closer.create();
        long l;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            Writer writer = (Writer)closer.register(sink.openStream());
            l = CharStreams.copy(reader, writer);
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

    public String read()
        throws IOException
    {
        Closer closer = Closer.create();
        String s;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            s = CharStreams.toString(reader);
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return s;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public String readFirstLine()
        throws IOException
    {
        Closer closer = Closer.create();
        String s;
        try
        {
            BufferedReader reader = (BufferedReader)closer.register(openBufferedStream());
            s = reader.readLine();
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return s;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public ImmutableList readLines()
        throws IOException
    {
        Closer closer = Closer.create();
        ImmutableList immutablelist;
        try
        {
            BufferedReader reader = (BufferedReader)closer.register(openBufferedStream());
            List result = Lists.newArrayList();
            String line;
            while((line = reader.readLine()) != null) 
                result.add(line);
            immutablelist = ImmutableList.copyOf(result);
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return immutablelist;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public Object readLines(LineProcessor processor)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(processor);
        closer = Closer.create();
        Object obj;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            obj = CharStreams.readLines(reader, processor);
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return obj;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public boolean isEmpty()
        throws IOException
    {
        Closer closer;
        Optional lengthIfKnown = lengthIfKnown();
        if(lengthIfKnown.isPresent())
            return ((Long)lengthIfKnown.get()).longValue() == 0L;
        closer = Closer.create();
        boolean flag;
        try
        {
            Reader reader = (Reader)closer.register(openStream());
            flag = reader.read() == -1;
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return flag;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public static CharSource concat(Iterable sources)
    {
        return new ConcatenatedCharSource(sources);
    }

    public static CharSource concat(Iterator sources)
    {
        return concat(((Iterable) (ImmutableList.copyOf(sources))));
    }

    public static transient CharSource concat(CharSource sources[])
    {
        return concat(((Iterable) (ImmutableList.copyOf(sources))));
    }

    public static CharSource wrap(CharSequence charSequence)
    {
        return ((CharSource) ((charSequence instanceof String) ? new StringCharSource((String)charSequence) : new CharSequenceCharSource(charSequence)));
    }

    public static CharSource empty()
    {
        return EmptyCharSource.INSTANCE;
    }
}
