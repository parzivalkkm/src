// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteSource.java

package com.google.common.io;

import com.google.common.base.*;
import com.google.common.collect.ImmutableList;
import com.google.common.hash.*;
import java.io.*;
import java.nio.charset.Charset;
import java.util.*;

// Referenced classes of package com.google.common.io:
//            Closer, ByteSink, ByteProcessor, ByteStreams, 
//            CharSource, MultiInputStream, BaseEncoding

public abstract class ByteSource
{
    private static final class ConcatenatedByteSource extends ByteSource
    {

        public InputStream openStream()
            throws IOException
        {
            return new MultiInputStream(sources.iterator());
        }

        public boolean isEmpty()
            throws IOException
        {
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                ByteSource source = (ByteSource)iterator.next();
                if(!source.isEmpty())
                    return false;
            }

            return true;
        }

        public Optional sizeIfKnown()
        {
            if(!(sources instanceof Collection))
                return Optional.absent();
            long result = 0L;
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                ByteSource source = (ByteSource)iterator.next();
                Optional sizeIfKnown = source.sizeIfKnown();
                if(!sizeIfKnown.isPresent())
                    return Optional.absent();
                result += ((Long)sizeIfKnown.get()).longValue();
                if(result < 0L)
                    return Optional.of(Long.valueOf(0x7fffffffffffffffL));
            }

            return Optional.of(Long.valueOf(result));
        }

        public long size()
            throws IOException
        {
            long result = 0L;
            for(Iterator iterator = sources.iterator(); iterator.hasNext();)
            {
                ByteSource source = (ByteSource)iterator.next();
                result += source.size();
                if(result < 0L)
                    return 0x7fffffffffffffffL;
            }

            return result;
        }

        public String toString()
        {
            return (new StringBuilder()).append("ByteSource.concat(").append(sources).append(")").toString();
        }

        final Iterable sources;

        ConcatenatedByteSource(Iterable sources)
        {
            this.sources = (Iterable)Preconditions.checkNotNull(sources);
        }
    }

    private static final class EmptyByteSource extends ByteArrayByteSource
    {

        public CharSource asCharSource(Charset charset)
        {
            Preconditions.checkNotNull(charset);
            return CharSource.empty();
        }

        public byte[] read()
        {
            return bytes;
        }

        public String toString()
        {
            return "ByteSource.empty()";
        }

        static final EmptyByteSource INSTANCE = new EmptyByteSource();


        EmptyByteSource()
        {
            super(new byte[0]);
        }
    }

    private static class ByteArrayByteSource extends ByteSource
    {

        public InputStream openStream()
        {
            return new ByteArrayInputStream(bytes, offset, length);
        }

        public InputStream openBufferedStream()
            throws IOException
        {
            return openStream();
        }

        public boolean isEmpty()
        {
            return length == 0;
        }

        public long size()
        {
            return (long)length;
        }

        public Optional sizeIfKnown()
        {
            return Optional.of(Long.valueOf(length));
        }

        public byte[] read()
        {
            return Arrays.copyOfRange(bytes, offset, offset + length);
        }

        public Object read(ByteProcessor processor)
            throws IOException
        {
            processor.processBytes(bytes, offset, length);
            return processor.getResult();
        }

        public long copyTo(OutputStream output)
            throws IOException
        {
            output.write(bytes, offset, length);
            return (long)length;
        }

        public HashCode hash(HashFunction hashFunction)
            throws IOException
        {
            return hashFunction.hashBytes(bytes, offset, length);
        }

        public ByteSource slice(long offset, long length)
        {
            Preconditions.checkArgument(offset >= 0L, "offset (%s) may not be negative", offset);
            Preconditions.checkArgument(length >= 0L, "length (%s) may not be negative", length);
            offset = Math.min(offset, this.length);
            length = Math.min(length, (long)this.length - offset);
            int newOffset = this.offset + (int)offset;
            return new ByteArrayByteSource(bytes, newOffset, (int)length);
        }

        public String toString()
        {
            return (new StringBuilder()).append("ByteSource.wrap(").append(Ascii.truncate(BaseEncoding.base16().encode(bytes, offset, length), 30, "...")).append(")").toString();
        }

        final byte bytes[];
        final int offset;
        final int length;

        ByteArrayByteSource(byte bytes[])
        {
            this(bytes, 0, bytes.length);
        }

        ByteArrayByteSource(byte bytes[], int offset, int length)
        {
            this.bytes = bytes;
            this.offset = offset;
            this.length = length;
        }
    }

    private final class SlicedByteSource extends ByteSource
    {

        public InputStream openStream()
            throws IOException
        {
            return sliceStream(ByteSource.this.openStream());
        }

        public InputStream openBufferedStream()
            throws IOException
        {
            return sliceStream(ByteSource.this.openBufferedStream());
        }

        private InputStream sliceStream(InputStream in)
            throws IOException
        {
            if(offset > 0L)
            {
                long skipped;
                Closer closer;
                try
                {
                    skipped = ByteStreams.skipUpTo(in, offset);
                }
                catch(Throwable e)
                {
                    closer = Closer.create();
                    closer.register(in);
                    throw closer.rethrow(e);
                }
                if(skipped < offset)
                {
                    in.close();
                    return new ByteArrayInputStream(new byte[0]);
                }
            }
            return ByteStreams.limit(in, length);
        }

        public ByteSource slice(long offset, long length)
        {
            Preconditions.checkArgument(offset >= 0L, "offset (%s) may not be negative", offset);
            Preconditions.checkArgument(length >= 0L, "length (%s) may not be negative", length);
            long maxLength = this.length - offset;
            return ByteSource.this.slice(this.offset + offset, Math.min(length, maxLength));
        }

        public boolean isEmpty()
            throws IOException
        {
            return length == 0L || isEmpty();
        }

        public Optional sizeIfKnown()
        {
            Optional optionalUnslicedSize = ByteSource.this.sizeIfKnown();
            if(optionalUnslicedSize.isPresent())
            {
                long unslicedSize = ((Long)optionalUnslicedSize.get()).longValue();
                long off = Math.min(offset, unslicedSize);
                return Optional.of(Long.valueOf(Math.min(length, unslicedSize - off)));
            } else
            {
                return Optional.absent();
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append(Object.this.toString()).append(".slice(").append(offset).append(", ").append(length).append(")").toString();
        }

        final long offset;
        final long length;
        final ByteSource this$0;

        SlicedByteSource(long offset, long length)
        {
            this$0 = ByteSource.this;
            super();
            Preconditions.checkArgument(offset >= 0L, "offset (%s) may not be negative", offset);
            Preconditions.checkArgument(length >= 0L, "length (%s) may not be negative", length);
            this.offset = offset;
            this.length = length;
        }
    }

    class AsCharSource extends CharSource
    {

        public ByteSource asByteSource(Charset charset)
        {
            if(charset.equals(this.charset))
                return ByteSource.this;
            else
                return super.asByteSource(charset);
        }

        public Reader openStream()
            throws IOException
        {
            return new InputStreamReader(ByteSource.this.openStream(), charset);
        }

        public String read()
            throws IOException
        {
            return new String(ByteSource.this.read(), charset);
        }

        public String toString()
        {
            return (new StringBuilder()).append(Object.this.toString()).append(".asCharSource(").append(charset).append(")").toString();
        }

        final Charset charset;
        final ByteSource this$0;

        AsCharSource(Charset charset)
        {
            this.this$0 = ByteSource.this;
            super();
            this.charset = (Charset)Preconditions.checkNotNull(charset);
        }
    }


    protected ByteSource()
    {
    }

    public CharSource asCharSource(Charset charset)
    {
        return new AsCharSource(charset);
    }

    public abstract InputStream openStream()
        throws IOException;

    public InputStream openBufferedStream()
        throws IOException
    {
        InputStream in = openStream();
        return (in instanceof BufferedInputStream) ? (BufferedInputStream)in : new BufferedInputStream(in);
    }

    public ByteSource slice(long offset, long length)
    {
        return new SlicedByteSource(offset, length);
    }

    public boolean isEmpty()
        throws IOException
    {
        Closer closer;
        Optional sizeIfKnown = sizeIfKnown();
        if(sizeIfKnown.isPresent())
            return ((Long)sizeIfKnown.get()).longValue() == 0L;
        closer = Closer.create();
        boolean flag;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            flag = in.read() == -1;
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

    public Optional sizeIfKnown()
    {
        return Optional.absent();
    }

    public long size()
        throws IOException
    {
        Closer closer;
        Optional sizeIfKnown = sizeIfKnown();
        if(sizeIfKnown.isPresent())
            return ((Long)sizeIfKnown.get()).longValue();
        closer = Closer.create();
        long l;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            l = countBySkipping(in);
        }
        catch(IOException ioexception)
        {
            closer.close();
            break MISSING_BLOCK_LABEL_70;
        }
        closer.close();
        return l;
        Exception exception;
        exception;
        closer.close();
        throw exception;
        closer = Closer.create();
        long l1;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            l1 = ByteStreams.exhaust(in);
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return l1;
        Exception exception1;
        exception1;
        closer.close();
        throw exception1;
    }

    private long countBySkipping(InputStream in)
        throws IOException
    {
        long count;
        long skipped;
        for(count = 0L; (skipped = ByteStreams.skipUpTo(in, 0x7fffffffL)) > 0L; count += skipped);
        return count;
    }

    public long copyTo(OutputStream output)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(output);
        closer = Closer.create();
        long l;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            l = ByteStreams.copy(in, output);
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

    public long copyTo(ByteSink sink)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(sink);
        closer = Closer.create();
        long l;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            OutputStream out = (OutputStream)closer.register(sink.openStream());
            l = ByteStreams.copy(in, out);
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

    public byte[] read()
        throws IOException
    {
        Closer closer = Closer.create();
        byte abyte0[];
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            Optional size = sizeIfKnown();
            abyte0 = size.isPresent() ? ByteStreams.toByteArray(in, ((Long)size.get()).longValue()) : ByteStreams.toByteArray(in);
        }
        catch(Throwable e)
        {
            throw closer.rethrow(e);
        }
        closer.close();
        return abyte0;
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public Object read(ByteProcessor processor)
        throws IOException
    {
        Closer closer;
        Preconditions.checkNotNull(processor);
        closer = Closer.create();
        Object obj;
        try
        {
            InputStream in = (InputStream)closer.register(openStream());
            obj = ByteStreams.readBytes(in, processor);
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

    public HashCode hash(HashFunction hashFunction)
        throws IOException
    {
        Hasher hasher = hashFunction.newHasher();
        copyTo(Funnels.asOutputStream(hasher));
        return hasher.hash();
    }

    public boolean contentEquals(ByteSource other)
        throws IOException
    {
        byte buf1[];
        byte buf2[];
        Closer closer;
        Preconditions.checkNotNull(other);
        buf1 = ByteStreams.createBuffer();
        buf2 = ByteStreams.createBuffer();
        closer = Closer.create();
        InputStream in1;
        InputStream in2;
        in1 = (InputStream)closer.register(openStream());
        in2 = (InputStream)closer.register(other.openStream());
_L2:
        int read1;
        boolean flag;
        read1 = ByteStreams.read(in1, buf1, 0, buf1.length);
        int read2 = ByteStreams.read(in2, buf2, 0, buf2.length);
        if(read1 == read2 && Arrays.equals(buf1, buf2))
            continue; /* Loop/switch isn't completed */
        flag = false;
        closer.close();
        return flag;
        if(read1 == buf1.length) goto _L2; else goto _L1
_L1:
        flag = true;
        closer.close();
        return flag;
        Throwable e;
        e;
        throw closer.rethrow(e);
        Exception exception;
        exception;
        closer.close();
        throw exception;
    }

    public static ByteSource concat(Iterable sources)
    {
        return new ConcatenatedByteSource(sources);
    }

    public static ByteSource concat(Iterator sources)
    {
        return concat(((Iterable) (ImmutableList.copyOf(sources))));
    }

    public static transient ByteSource concat(ByteSource sources[])
    {
        return concat(((Iterable) (ImmutableList.copyOf(sources))));
    }

    public static ByteSource wrap(byte b[])
    {
        return new ByteArrayByteSource(b);
    }

    public static ByteSource empty()
    {
        return EmptyByteSource.INSTANCE;
    }
}
