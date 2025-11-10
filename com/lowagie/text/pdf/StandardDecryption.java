// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.crypto.AESCipher;
import com.lowagie.text.pdf.crypto.ARCFOUREncryption;

public class StandardDecryption
{

    public StandardDecryption(byte abyte0[], int i, int j, int k)
    {
        iv = new byte[16];
        aes = k == 4;
        if(aes)
        {
            key = new byte[j];
            System.arraycopy(abyte0, i, key, 0, j);
        } else
        {
            arcfour = new ARCFOUREncryption();
            arcfour.prepareARCFOURKey(abyte0, i, j);
        }
    }

    public byte[] update(byte abyte0[], int i, int j)
    {
        if(aes)
        {
            if(initiated)
                return cipher.update(abyte0, i, j);
            int k = Math.min(iv.length - ivptr, j);
            System.arraycopy(abyte0, i, iv, ivptr, k);
            i += k;
            j -= k;
            ivptr += k;
            if(ivptr == iv.length)
            {
                cipher = new AESCipher(false, key, iv);
                initiated = true;
                if(j > 0)
                    return cipher.update(abyte0, i, j);
            }
            return null;
        } else
        {
            byte abyte1[] = new byte[j];
            arcfour.encryptARCFOUR(abyte0, i, j, abyte1, 0);
            return abyte1;
        }
    }

    public byte[] finish()
    {
        if(aes)
            return cipher.doFinal();
        else
            return null;
    }

    protected ARCFOUREncryption arcfour;
    protected AESCipher cipher;
    private byte key[];
    private static final int AES_128 = 4;
    private boolean aes;
    private boolean initiated;
    private byte iv[];
    private int ivptr;
}
