// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashingInputStream.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.*;

// Referenced classes of package com.google.common.hash:
//            Hasher, HashFunction, HashCode

public final class HashingInputStream extends FilterInputStream
{

    public HashingInputStream(HashFunction hashFunction, InputStream in)
    {
        super((InputStream)Preconditions.checkNotNull(in));
        hasher = (Hasher)Preconditions.checkNotNull(hashFunction.newHasher());
    }

    public int read()
        throws IOException
    {
        int b = in.read();
        if(b != -1)
            hasher.putByte((byte)b);
        return b;
    }

    public int read(byte bytes[], int off, int len)
        throws IOException
    {
        int numOfBytesRead = in.read(bytes, off, len);
        if(numOfBytesRead != -1)
            hasher.putBytes(bytes, off, numOfBytesRead);
        return numOfBytesRead;
    }

    public boolean markSupported()
    {
        return false;
    }

    public void mark(int i)
    {
    }

    public void reset()
        throws IOException
    {
        throw new IOException("reset not supported");
    }

    public HashCode hash()
    {
        return hasher.hash();
    }

    private final Hasher hasher;
}
