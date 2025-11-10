// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.crypto.AESCipher;
import com.lowagie.text.pdf.crypto.ARCFOUREncryption;
import com.lowagie.text.pdf.crypto.IVGenerator;
import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamEncryption extends OutputStream
{

    public OutputStreamEncryption(OutputStream outputstream, byte abyte0[], int i, int j, int k)
    {
        sb = new byte[1];
        try
        {
            out = outputstream;
            aes = k == 4;
            if(aes)
            {
                byte abyte1[] = IVGenerator.getIV();
                byte abyte2[] = new byte[j];
                System.arraycopy(abyte0, i, abyte2, 0, j);
                cipher = new AESCipher(true, abyte2, abyte1);
                write(abyte1);
            } else
            {
                arcfour = new ARCFOUREncryption();
                arcfour.prepareARCFOURKey(abyte0, i, j);
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public OutputStreamEncryption(OutputStream outputstream, byte abyte0[], int i)
    {
        this(outputstream, abyte0, 0, abyte0.length, i);
    }

    public void close()
        throws IOException
    {
        finish();
        out.close();
    }

    public void flush()
        throws IOException
    {
        out.flush();
    }

    public void write(byte abyte0[])
        throws IOException
    {
        write(abyte0, 0, abyte0.length);
    }

    public void write(int i)
        throws IOException
    {
        sb[0] = (byte)i;
        write(sb, 0, 1);
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        if(aes)
        {
            byte abyte1[] = cipher.update(abyte0, i, j);
            if(abyte1 == null || abyte1.length == 0)
                return;
            out.write(abyte1, 0, abyte1.length);
        } else
        {
            byte abyte2[] = new byte[Math.min(j, 4192)];
            while(j > 0) 
            {
                int k = Math.min(j, abyte2.length);
                arcfour.encryptARCFOUR(abyte0, i, k, abyte2, 0);
                out.write(abyte2, 0, k);
                j -= k;
                i += k;
            }
        }
    }

    public void finish()
        throws IOException
    {
        if(!finished)
        {
            finished = true;
            if(aes)
            {
                byte abyte0[];
                try
                {
                    abyte0 = cipher.doFinal();
                }
                catch(Exception exception)
                {
                    throw new ExceptionConverter(exception);
                }
                out.write(abyte0, 0, abyte0.length);
            }
        }
    }

    protected OutputStream out;
    protected ARCFOUREncryption arcfour;
    protected AESCipher cipher;
    private byte sb[];
    private static final int AES_128 = 4;
    private boolean aes;
    private boolean finished;
}
