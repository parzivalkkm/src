// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNonStreamingHashFunction.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, Hasher, HashCode, AbstractHasher, 
//            PrimitiveSink

abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction
{
    private static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream
    {

        void write(ByteBuffer input)
        {
            int remaining = input.remaining();
            if(count + remaining > buf.length)
                buf = Arrays.copyOf(buf, count + remaining);
            input.get(buf, count, remaining);
            count += remaining;
        }

        byte[] byteArray()
        {
            return buf;
        }

        int length()
        {
            return count;
        }

        ExposedByteArrayOutputStream(int expectedInputSize)
        {
            super(expectedInputSize);
        }
    }

    private final class BufferingHasher extends AbstractHasher
    {

        public Hasher putByte(byte b)
        {
            stream.write(b);
            return this;
        }

        public Hasher putBytes(byte bytes[], int off, int len)
        {
            stream.write(bytes, off, len);
            return this;
        }

        public Hasher putBytes(ByteBuffer bytes)
        {
            stream.write(bytes);
            return this;
        }

        public HashCode hash()
        {
            return hashBytes(stream.byteArray(), 0, stream.length());
        }

        public volatile PrimitiveSink putBytes(ByteBuffer bytebuffer)
        {
            return putBytes(bytebuffer);
        }

        public volatile PrimitiveSink putBytes(byte abyte0[], int i, int j)
        {
            return putBytes(abyte0, i, j);
        }

        public volatile PrimitiveSink putByte(byte byte0)
        {
            return putByte(byte0);
        }

        final ExposedByteArrayOutputStream stream;
        final AbstractNonStreamingHashFunction this$0;

        BufferingHasher(int expectedInputSize)
        {
            this$0 = AbstractNonStreamingHashFunction.this;
            super();
            stream = new ExposedByteArrayOutputStream(expectedInputSize);
        }
    }


    AbstractNonStreamingHashFunction()
    {
    }

    public Hasher newHasher()
    {
        return newHasher(32);
    }

    public Hasher newHasher(int expectedInputSize)
    {
        Preconditions.checkArgument(expectedInputSize >= 0);
        return new BufferingHasher(expectedInputSize);
    }

    public HashCode hashInt(int input)
    {
        return hashBytes(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(input).array());
    }

    public HashCode hashLong(long input)
    {
        return hashBytes(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(input).array());
    }

    public HashCode hashUnencodedChars(CharSequence input)
    {
        int len = input.length();
        ByteBuffer buffer = ByteBuffer.allocate(len * 2).order(ByteOrder.LITTLE_ENDIAN);
        for(int i = 0; i < len; i++)
            buffer.putChar(input.charAt(i));

        return hashBytes(buffer.array());
    }

    public HashCode hashString(CharSequence input, Charset charset)
    {
        return hashBytes(input.toString().getBytes(charset));
    }

    public abstract HashCode hashBytes(byte abyte0[], int i, int j);

    public HashCode hashBytes(ByteBuffer input)
    {
        return newHasher(input.remaining()).putBytes(input).hash();
    }
}
