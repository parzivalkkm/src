// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractHasher.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            Hasher, Funnel, PrimitiveSink

abstract class AbstractHasher
    implements Hasher
{

    AbstractHasher()
    {
    }

    public final Hasher putBoolean(boolean b)
    {
        return putByte(((byte)(b ? 1 : 0)));
    }

    public final Hasher putDouble(double d)
    {
        return putLong(Double.doubleToRawLongBits(d));
    }

    public final Hasher putFloat(float f)
    {
        return putInt(Float.floatToRawIntBits(f));
    }

    public Hasher putUnencodedChars(CharSequence charSequence)
    {
        int i = 0;
        for(int len = charSequence.length(); i < len; i++)
            putChar(charSequence.charAt(i));

        return this;
    }

    public Hasher putString(CharSequence charSequence, Charset charset)
    {
        return putBytes(charSequence.toString().getBytes(charset));
    }

    public Hasher putBytes(byte bytes[])
    {
        return putBytes(bytes, 0, bytes.length);
    }

    public Hasher putBytes(byte bytes[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        for(int i = 0; i < len; i++)
            putByte(bytes[off + i]);

        return this;
    }

    public Hasher putBytes(ByteBuffer b)
    {
        if(b.hasArray())
        {
            putBytes(b.array(), b.arrayOffset() + b.position(), b.remaining());
            b.position(b.limit());
        } else
        {
            for(int remaining = b.remaining(); remaining > 0; remaining--)
                putByte(b.get());

        }
        return this;
    }

    public Hasher putShort(short s)
    {
        putByte((byte)s);
        putByte((byte)(s >>> 8));
        return this;
    }

    public Hasher putInt(int i)
    {
        putByte((byte)i);
        putByte((byte)(i >>> 8));
        putByte((byte)(i >>> 16));
        putByte((byte)(i >>> 24));
        return this;
    }

    public Hasher putLong(long l)
    {
        for(int i = 0; i < 64; i += 8)
            putByte((byte)(int)(l >>> i));

        return this;
    }

    public Hasher putChar(char c)
    {
        putByte((byte)c);
        putByte((byte)(c >>> 8));
        return this;
    }

    public Hasher putObject(Object instance, Funnel funnel)
    {
        funnel.funnel(instance, this);
        return this;
    }

    public volatile PrimitiveSink putString(CharSequence charsequence, Charset charset)
    {
        return putString(charsequence, charset);
    }

    public volatile PrimitiveSink putUnencodedChars(CharSequence charsequence)
    {
        return putUnencodedChars(charsequence);
    }

    public volatile PrimitiveSink putChar(char c)
    {
        return putChar(c);
    }

    public volatile PrimitiveSink putBoolean(boolean flag)
    {
        return putBoolean(flag);
    }

    public volatile PrimitiveSink putDouble(double d)
    {
        return putDouble(d);
    }

    public volatile PrimitiveSink putFloat(float f)
    {
        return putFloat(f);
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
}
