// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.io;

import java.io.*;
import org.bouncycastle.crypto.Mac;

public class MacInputStream extends FilterInputStream
{

    public MacInputStream(InputStream inputstream, Mac mac1)
    {
        super(inputstream);
        mac = mac1;
    }

    public int read()
        throws IOException
    {
        int i = in.read();
        if(i >= 0)
            mac.update((byte)i);
        return i;
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        int k = in.read(abyte0, i, j);
        if(k >= 0)
            mac.update(abyte0, i, k);
        return k;
    }

    public Mac getMac()
    {
        return mac;
    }

    protected Mac mac;
}
