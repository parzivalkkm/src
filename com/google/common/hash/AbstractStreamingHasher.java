// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractStreamingHasher.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// Referenced classes of package com.google.common.hash:
//            AbstractHasher, Hasher, HashCode, PrimitiveSink

abstract class AbstractStreamingHasher extends AbstractHasher
{

    protected AbstractStreamingHasher(int chunkSize)
    {
        this(chunkSize, chunkSize);
    }

    protected AbstractStreamingHasher(int chunkSize, int bufferSize)
    {
        Preconditions.checkArgument(bufferSize % chunkSize == 0);
        buffer = ByteBuffer.allocate(bufferSize + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.bufferSize = bufferSize;
        this.chunkSize = chunkSize;
    }

    protected abstract void process(ByteBuffer bytebuffer);

    protected void processRemaining(ByteBuffer bb)
    {
        bb.position(bb.limit());
        bb.limit(chunkSize + 7);
        for(; bb.position() < chunkSize; bb.putLong(0L));
        bb.limit(chunkSize);
        bb.flip();
        process(bb);
    }

    public final Hasher putBytes(byte bytes[], int off, int len)
    {
        return putBytesInternal(ByteBuffer.wrap(bytes, off, len).order(ByteOrder.LITTLE_ENDIAN));
    }

    public final Hasher putBytes(ByteBuffer readBuffer)
    {
        ByteOrder order = readBuffer.order();
        Hasher hasher;
        readBuffer.order(ByteOrder.LITTLE_ENDIAN);
        hasher = putBytesInternal(readBuffer);
        readBuffer.order(order);
        return hasher;
        Exception exception;
        exception;
        readBuffer.order(order);
        throw exception;
    }

    private Hasher putBytesInternal(ByteBuffer readBuffer)
    {
        if(readBuffer.remaining() <= buffer.remaining())
        {
            buffer.put(readBuffer);
            munchIfFull();
            return this;
        }
        int bytesToCopy = bufferSize - buffer.position();
        for(int i = 0; i < bytesToCopy; i++)
            buffer.put(readBuffer.get());

        munch();
        for(; readBuffer.remaining() >= chunkSize; process(readBuffer));
        buffer.put(readBuffer);
        return this;
    }

    public final Hasher putByte(byte b)
    {
        buffer.put(b);
        munchIfFull();
        return this;
    }

    public final Hasher putShort(short s)
    {
        buffer.putShort(s);
        munchIfFull();
        return this;
    }

    public final Hasher putChar(char c)
    {
        buffer.putChar(c);
        munchIfFull();
        return this;
    }

    public final Hasher putInt(int i)
    {
        buffer.putInt(i);
        munchIfFull();
        return this;
    }

    public final Hasher putLong(long l)
    {
        buffer.putLong(l);
        munchIfFull();
        return this;
    }

    public final HashCode hash()
    {
        munch();
        buffer.flip();
        if(buffer.remaining() > 0)
        {
            processRemaining(buffer);
            buffer.position(buffer.limit());
        }
        return makeHash();
    }

    protected abstract HashCode makeHash();

    private void munchIfFull()
    {
        if(buffer.remaining() < 8)
            munch();
    }

    private void munch()
    {
        buffer.flip();
        for(; buffer.remaining() >= chunkSize; process(buffer));
        buffer.compact();
    }

    public volatile PrimitiveSink putChar(char c)
    {
        return putChar(c);
    }

    public volatile PrimitiveSink putLong(long l)
    {
        return putLong(l);
    }

    public volatile PrimitiveSink putInt(int i)
    {
        return putInt(i);
    }

    public volatile PrimitiveSink putShort(short word0)
    {
        return putShort(word0);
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

    private final ByteBuffer buffer;
    private final int bufferSize;
    private final int chunkSize;
}
