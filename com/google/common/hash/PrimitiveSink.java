// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveSink.java

package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public interface PrimitiveSink
{

    public abstract PrimitiveSink putByte(byte byte0);

    public abstract PrimitiveSink putBytes(byte abyte0[]);

    public abstract PrimitiveSink putBytes(byte abyte0[], int i, int j);

    public abstract PrimitiveSink putBytes(ByteBuffer bytebuffer);

    public abstract PrimitiveSink putShort(short word0);

    public abstract PrimitiveSink putInt(int i);

    public abstract PrimitiveSink putLong(long l);

    public abstract PrimitiveSink putFloat(float f);

    public abstract PrimitiveSink putDouble(double d);

    public abstract PrimitiveSink putBoolean(boolean flag);

    public abstract PrimitiveSink putChar(char c);

    public abstract PrimitiveSink putUnencodedChars(CharSequence charsequence);

    public abstract PrimitiveSink putString(CharSequence charsequence, Charset charset);
}
