// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            BlockCipherPadding

public class PKCS7Padding
    implements BlockCipherPadding
{

    public PKCS7Padding()
    {
    }

    public void init(SecureRandom securerandom)
        throws IllegalArgumentException
    {
    }

    public String getPaddingName()
    {
        return "PKCS7";
    }

    public int addPadding(byte abyte0[], int i)
    {
        byte byte0 = (byte)(abyte0.length - i);
        for(; i < abyte0.length; i++)
            abyte0[i] = byte0;

        return byte0;
    }

    public int padCount(byte abyte0[])
        throws InvalidCipherTextException
    {
        int i = abyte0[abyte0.length - 1] & 0xff;
        if(i > abyte0.length)
            throw new InvalidCipherTextException("pad block corrupted");
        for(int j = 1; j <= i; j++)
            if(abyte0[abyte0.length - j] != i)
                throw new InvalidCipherTextException("pad block corrupted");

        return i;
    }
}
