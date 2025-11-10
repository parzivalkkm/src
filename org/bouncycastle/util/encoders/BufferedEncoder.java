// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.encoders;


// Referenced classes of package org.bouncycastle.util.encoders:
//            Translator

public class BufferedEncoder
{

    public BufferedEncoder(Translator translator1, int i)
    {
        translator = translator1;
        if(i % translator1.getEncodedBlockSize() != 0)
        {
            throw new IllegalArgumentException("buffer size not multiple of input block size");
        } else
        {
            buf = new byte[i];
            bufOff = 0;
            return;
        }
    }

    public int processByte(byte byte0, byte abyte0[], int i)
    {
        int j = 0;
        buf[bufOff++] = byte0;
        if(bufOff == buf.length)
        {
            j = translator.encode(buf, 0, buf.length, abyte0, i);
            bufOff = 0;
        }
        return j;
    }

    public int processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        if(j < 0)
            throw new IllegalArgumentException("Can't have a negative input length!");
        int l = 0;
        int i1 = buf.length - bufOff;
        if(j > i1)
        {
            System.arraycopy(abyte0, i, buf, bufOff, i1);
            l += translator.encode(buf, 0, buf.length, abyte1, k);
            bufOff = 0;
            j -= i1;
            i += i1;
            k += l;
            int j1 = j - j % buf.length;
            l += translator.encode(abyte0, i, j1, abyte1, k);
            j -= j1;
            i += j1;
        }
        if(j != 0)
        {
            System.arraycopy(abyte0, i, buf, bufOff, j);
            bufOff += j;
        }
        return l;
    }

    protected byte buf[];
    protected int bufOff;
    protected Translator translator;
}
