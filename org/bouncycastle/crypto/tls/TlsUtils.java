// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.*;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsProtocolHandler

public class TlsUtils
{

    public TlsUtils()
    {
    }

    static byte[] toByteArray(String s)
    {
        char ac[] = s.toCharArray();
        byte abyte0[] = new byte[ac.length];
        for(int i = 0; i != abyte0.length; i++)
            abyte0[i] = (byte)ac[i];

        return abyte0;
    }

    protected static void writeUint8(short word0, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(word0);
    }

    protected static void writeUint8(short word0, byte abyte0[], int i)
    {
        abyte0[i] = (byte)word0;
    }

    protected static void writeUint16(int i, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(i >> 8);
        outputstream.write(i);
    }

    protected static void writeUint16(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)(i >> 8);
        abyte0[j + 1] = (byte)i;
    }

    protected static void writeUint24(int i, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(i >> 16);
        outputstream.write(i >> 8);
        outputstream.write(i);
    }

    protected static void writeUint24(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)(i >> 16);
        abyte0[j + 1] = (byte)(i >> 8);
        abyte0[j + 2] = (byte)i;
    }

    protected static void writeUint32(long l, OutputStream outputstream)
        throws IOException
    {
        outputstream.write((int)(l >> 24));
        outputstream.write((int)(l >> 16));
        outputstream.write((int)(l >> 8));
        outputstream.write((int)l);
    }

    protected static void writeUint32(long l, byte abyte0[], int i)
    {
        abyte0[i] = (byte)(int)(l >> 24);
        abyte0[i + 1] = (byte)(int)(l >> 16);
        abyte0[i + 2] = (byte)(int)(l >> 8);
        abyte0[i + 3] = (byte)(int)l;
    }

    protected static void writeUint64(long l, OutputStream outputstream)
        throws IOException
    {
        outputstream.write((int)(l >> 56));
        outputstream.write((int)(l >> 48));
        outputstream.write((int)(l >> 40));
        outputstream.write((int)(l >> 32));
        outputstream.write((int)(l >> 24));
        outputstream.write((int)(l >> 16));
        outputstream.write((int)(l >> 8));
        outputstream.write((int)l);
    }

    protected static void writeUint64(long l, byte abyte0[], int i)
    {
        abyte0[i] = (byte)(int)(l >> 56);
        abyte0[i + 1] = (byte)(int)(l >> 48);
        abyte0[i + 2] = (byte)(int)(l >> 40);
        abyte0[i + 3] = (byte)(int)(l >> 32);
        abyte0[i + 4] = (byte)(int)(l >> 24);
        abyte0[i + 5] = (byte)(int)(l >> 16);
        abyte0[i + 6] = (byte)(int)(l >> 8);
        abyte0[i + 7] = (byte)(int)l;
    }

    protected static short readUint8(InputStream inputstream)
        throws IOException
    {
        int i = inputstream.read();
        if(i == -1)
            throw new EOFException();
        else
            return (short)i;
    }

    protected static int readUint16(InputStream inputstream)
        throws IOException
    {
        int i = inputstream.read();
        int j = inputstream.read();
        if((i | j) < 0)
            throw new EOFException();
        else
            return i << 8 | j;
    }

    protected static int readUint24(InputStream inputstream)
        throws IOException
    {
        int i = inputstream.read();
        int j = inputstream.read();
        int k = inputstream.read();
        if((i | j | k) < 0)
            throw new EOFException();
        else
            return i << 16 | j << 8 | k;
    }

    protected static long readUint32(InputStream inputstream)
        throws IOException
    {
        int i = inputstream.read();
        int j = inputstream.read();
        int k = inputstream.read();
        int l = inputstream.read();
        if((i | j | k | l) < 0)
            throw new EOFException();
        else
            return (long)i << 24 | (long)j << 16 | (long)k << 8 | (long)l;
    }

    protected static void readFully(byte abyte0[], InputStream inputstream)
        throws IOException
    {
        int i = 0;
        boolean flag = false;
        do
        {
            int j = inputstream.read(abyte0, i, abyte0.length - i);
            if(j == -1)
                throw new EOFException();
            i += j;
        } while(i != abyte0.length);
    }

    protected static void checkVersion(byte abyte0[], TlsProtocolHandler tlsprotocolhandler)
        throws IOException
    {
        if(abyte0[0] != 3 || abyte0[1] != 1)
            tlsprotocolhandler.failWithError((short)2, (short)70);
    }

    protected static void checkVersion(InputStream inputstream, TlsProtocolHandler tlsprotocolhandler)
        throws IOException
    {
        int i = inputstream.read();
        int j = inputstream.read();
        if(i != 3 || j != 1)
            tlsprotocolhandler.failWithError((short)2, (short)70);
    }

    protected static void writeVersion(OutputStream outputstream)
        throws IOException
    {
        outputstream.write(3);
        outputstream.write(1);
    }

    private static void hmac_hash(Digest digest, byte abyte0[], byte abyte1[], byte abyte2[])
    {
        HMac hmac = new HMac(digest);
        KeyParameter keyparameter = new KeyParameter(abyte0);
        byte abyte3[] = abyte1;
        int i = digest.getDigestSize();
        int j = ((abyte2.length + i) - 1) / i;
        byte abyte4[] = new byte[hmac.getMacSize()];
        byte abyte5[] = new byte[hmac.getMacSize()];
        for(int k = 0; k < j; k++)
        {
            hmac.init(keyparameter);
            hmac.update(abyte3, 0, abyte3.length);
            hmac.doFinal(abyte4, 0);
            abyte3 = abyte4;
            hmac.init(keyparameter);
            hmac.update(abyte3, 0, abyte3.length);
            hmac.update(abyte1, 0, abyte1.length);
            hmac.doFinal(abyte5, 0);
            System.arraycopy(abyte5, 0, abyte2, i * k, Math.min(i, abyte2.length - i * k));
        }

    }

    protected static void PRF(byte abyte0[], byte abyte1[], byte abyte2[], byte abyte3[])
    {
        int i = (abyte0.length + 1) / 2;
        byte abyte4[] = new byte[i];
        byte abyte5[] = new byte[i];
        System.arraycopy(abyte0, 0, abyte4, 0, i);
        System.arraycopy(abyte0, abyte0.length - i, abyte5, 0, i);
        byte abyte6[] = new byte[abyte1.length + abyte2.length];
        System.arraycopy(abyte1, 0, abyte6, 0, abyte1.length);
        System.arraycopy(abyte2, 0, abyte6, abyte1.length, abyte2.length);
        byte abyte7[] = new byte[abyte3.length];
        hmac_hash(new MD5Digest(), abyte4, abyte6, abyte7);
        hmac_hash(new SHA1Digest(), abyte5, abyte6, abyte3);
        for(int j = 0; j < abyte3.length; j++)
            abyte3[j] ^= abyte7[j];

    }
}
