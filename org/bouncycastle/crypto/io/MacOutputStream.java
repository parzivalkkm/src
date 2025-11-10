// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.io;

import java.io.*;
import org.bouncycastle.crypto.Mac;

public class MacOutputStream extends FilterOutputStream
{

    public MacOutputStream(OutputStream outputstream, Mac mac1)
    {
        super(outputstream);
        mac = mac1;
    }

    public void write(int i)
        throws IOException
    {
        mac.update((byte)i);
        out.write(i);
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        mac.update(abyte0, i, j);
        out.write(abyte0, i, j);
    }

    public Mac getMac()
    {
        return mac;
    }

    protected Mac mac;
}
