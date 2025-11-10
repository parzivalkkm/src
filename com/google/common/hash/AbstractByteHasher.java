// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractByteHasher.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.primitives.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// Referenced classes of package com.google.common.hash:
//            AbstractHasher, Hasher, PrimitiveSink

abstract class AbstractByteHasher extends AbstractHasher
{

    AbstractByteHasher()
    {
        scratch = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }

    protected abstract void update(byte byte0);

    protected void update(byte b[])
    {
        update(b, 0, b.length);
    }

    protected void update(byte b[], int off, int len)
    {
        for(int i = off; i < off + len; i++)
            update(b[i]);

    }

    protected void update(ByteBuffer b)
    {
        if(b.hasArray())
        {
            update(b.array(), b.arrayOffset() + b.position(), b.remaining());
            b.position(b.limit());
        } else
        {
            for(int remaining = b.remaining(); remaining > 0; remaining--)
                update(b.get());

        }
    }

    private Hasher update(int bytes)
    {
        update(scratch.array(), 0, bytes);
        scratch.clear();
        break MISSING_BLOCK_LABEL_35;
        Exception exception;
        exception;
        scratch.clear();
        throw exception;
        return this;
    }

    public Hasher putByte(byte b)
    {
        update(b);
        return this;
    }

    public Hasher putBytes(byte bytes[])
    {
        Preconditions.checkNotNull(bytes);
        update(bytes);
        return this;
    }

    public Hasher putBytes(byte bytes[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        update(bytes, off, len);
        return this;
    }

    public Hasher putBytes(ByteBuffer bytes)
    {
        update(bytes);
        return this;
    }

    public Hasher putShort(short s)
    {
        scratch.putShort(s);
        return update(2);
    }

    public Hasher putInt(int i)
    {
        scratch.putInt(i);
        return update(4);
    }

    public Hasher putLong(long l)
    {
        scratch.putLong(l);
        return update(8);
    }

    public Hasher putChar(char c)
    {
        scratch.putChar(c);
        return update(2);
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

    public volatile PrimitiveSink putBytes(byte abyte0[])
    {
        return putBytes(abyte0);
    }

    public volatile PrimitiveSink putByte(byte byte0)
    {
        return putByte(byte0);
    }

    private final ByteBuffer scratch;
}
