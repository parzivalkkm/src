// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashFunction.java

package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            Hasher, HashCode, Funnel

public interface HashFunction
{

    public abstract Hasher newHasher();

    public abstract Hasher newHasher(int i);

    public abstract HashCode hashInt(int i);

    public abstract HashCode hashLong(long l);

    public abstract HashCode hashBytes(byte abyte0[]);

    public abstract HashCode hashBytes(byte abyte0[], int i, int j);

    public abstract HashCode hashBytes(ByteBuffer bytebuffer);

    public abstract HashCode hashUnencodedChars(CharSequence charsequence);

    public abstract HashCode hashString(CharSequence charsequence, Charset charset);

    public abstract HashCode hashObject(Object obj, Funnel funnel);

    public abstract int bits();
}
