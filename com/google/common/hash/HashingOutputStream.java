// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashingOutputStream.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.*;

// Referenced classes of package com.google.common.hash:
//            Hasher, HashFunction, HashCode

public final class HashingOutputStream extends FilterOutputStream
{

    public HashingOutputStream(HashFunction hashFunction, OutputStream out)
    {
        super((OutputStream)Preconditions.checkNotNull(out));
        hasher = (Hasher)Preconditions.checkNotNull(hashFunction.newHasher());
    }

    public void write(int b)
        throws IOException
    {
        hasher.putByte((byte)b);
        out.write(b);
    }

    public void write(byte bytes[], int off, int len)
        throws IOException
    {
        hasher.putBytes(bytes, off, len);
        out.write(bytes, off, len);
    }

    public HashCode hash()
    {
        return hasher.hash();
    }

    public void close()
        throws IOException
    {
        out.close();
    }

    private final Hasher hasher;
}
