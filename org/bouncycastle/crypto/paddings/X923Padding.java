// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            BlockCipherPadding

public class X923Padding
    implements BlockCipherPadding
{

    public X923Padding()
    {
        random = null;
    }

    public void init(SecureRandom securerandom)
        throws IllegalArgumentException
    {
        random = securerandom;
    }

    public String getPaddingName()
    {
        return "X9.23";
    }

    public int addPadding(byte abyte0[], int i)
    {
        byte byte0 = (byte)(abyte0.length - i);
        for(; i < abyte0.length - 1; i++)
            if(random == null)
                abyte0[i] = 0;
            else
                abyte0[i] = (byte)random.nextInt();

        abyte0[i] = byte0;
        return byte0;
    }

    public int padCount(byte abyte0[])
        throws InvalidCipherTextException
    {
        int i = abyte0[abyte0.length - 1] & 0xff;
        if(i > abyte0.length)
            throw new InvalidCipherTextException("pad block corrupted");
        else
            return i;
    }

    SecureRandom random;
}
