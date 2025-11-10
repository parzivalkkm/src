// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractHashFunction.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            HashFunction, Hasher, Funnel, HashCode

abstract class AbstractHashFunction
    implements HashFunction
{

    AbstractHashFunction()
    {
    }

    public HashCode hashObject(Object instance, Funnel funnel)
    {
        return newHasher().putObject(instance, funnel).hash();
    }

    public HashCode hashUnencodedChars(CharSequence input)
    {
        int len = input.length();
        return newHasher(len * 2).putUnencodedChars(input).hash();
    }

    public HashCode hashString(CharSequence input, Charset charset)
    {
        return newHasher().putString(input, charset).hash();
    }

    public HashCode hashInt(int input)
    {
        return newHasher(4).putInt(input).hash();
    }

    public HashCode hashLong(long input)
    {
        return newHasher(8).putLong(input).hash();
    }

    public HashCode hashBytes(byte input[])
    {
        return hashBytes(input, 0, input.length);
    }

    public HashCode hashBytes(byte input[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, input.length);
        return newHasher(len).putBytes(input, off, len).hash();
    }

    public HashCode hashBytes(ByteBuffer input)
    {
        return newHasher(input.remaining()).putBytes(input).hash();
    }

    public Hasher newHasher(int expectedInputSize)
    {
        Preconditions.checkArgument(expectedInputSize >= 0, "expectedInputSize must be >= 0 but was %s", expectedInputSize);
        return newHasher();
    }
}
