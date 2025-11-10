// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.crypto;


public class ARCFOUREncryption
{

    public ARCFOUREncryption()
    {
        state = new byte[256];
    }

    public void prepareARCFOURKey(byte abyte0[])
    {
        prepareARCFOURKey(abyte0, 0, abyte0.length);
    }

    public void prepareARCFOURKey(byte abyte0[], int i, int j)
    {
        int k = 0;
        int l = 0;
        for(int i1 = 0; i1 < 256; i1++)
            state[i1] = (byte)i1;

        x = 0;
        y = 0;
        for(int j1 = 0; j1 < 256; j1++)
        {
            l = abyte0[k + i] + state[j1] + l & 0xff;
            byte byte0 = state[j1];
            state[j1] = state[l];
            state[l] = byte0;
            k = (k + 1) % j;
        }

    }

    public void encryptARCFOUR(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        int l = j + i;
        for(int i1 = i; i1 < l; i1++)
        {
            x = x + 1 & 0xff;
            y = state[x] + y & 0xff;
            byte byte0 = state[x];
            state[x] = state[y];
            state[y] = byte0;
            abyte1[(i1 - i) + k] = (byte)(abyte0[i1] ^ state[state[x] + state[y] & 0xff]);
        }

    }

    public void encryptARCFOUR(byte abyte0[], int i, int j)
    {
        encryptARCFOUR(abyte0, i, j, abyte0, i);
    }

    public void encryptARCFOUR(byte abyte0[], byte abyte1[])
    {
        encryptARCFOUR(abyte0, 0, abyte0.length, abyte1, 0);
    }

    public void encryptARCFOUR(byte abyte0[])
    {
        encryptARCFOUR(abyte0, 0, abyte0.length, abyte0, 0);
    }

    private byte state[];
    private int x;
    private int y;
}
