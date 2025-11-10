// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hasher.java

package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            PrimitiveSink, Funnel, HashCode

public interface Hasher
    extends PrimitiveSink
{

    public abstract Hasher putByte(byte byte0);

    public abstract Hasher putBytes(byte abyte0[]);

    public abstract Hasher putBytes(byte abyte0[], int i, int j);

    public abstract Hasher putBytes(ByteBuffer bytebuffer);

    public abstract Hasher putShort(short word0);

    public abstract Hasher putInt(int i);

    public abstract Hasher putLong(long l);

    public abstract Hasher putFloat(float f);

    public abstract Hasher putDouble(double d);

    public abstract Hasher putBoolean(boolean flag);

    public abstract Hasher putChar(char c);

    public abstract Hasher putUnencodedChars(CharSequence charsequence);

    public abstract Hasher putString(CharSequence charsequence, Charset charset);

    public abstract Hasher putObject(Object obj, Funnel funnel);

    public abstract HashCode hash();

    /**
     * @deprecated Method hashCode is deprecated
     */

    public abstract int hashCode();
}
