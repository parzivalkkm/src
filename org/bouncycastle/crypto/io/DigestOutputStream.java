// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.io;

import java.io.*;
import org.bouncycastle.crypto.Digest;

public class DigestOutputStream extends FilterOutputStream
{

    public DigestOutputStream(OutputStream outputstream, Digest digest1)
    {
        super(outputstream);
        digest = digest1;
    }

    public void write(int i)
        throws IOException
    {
        digest.update((byte)i);
        out.write(i);
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        digest.update(abyte0, i, j);
        out.write(abyte0, i, j);
    }

    public Digest getDigest()
    {
        return digest;
    }

    protected Digest digest;
}
