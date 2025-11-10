// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            BlockCipherPadding

public class ISO7816d4Padding
    implements BlockCipherPadding
{

    public ISO7816d4Padding()
    {
    }

    public void init(SecureRandom securerandom)
        throws IllegalArgumentException
    {
    }

    public String getPaddingName()
    {
        return "ISO7816-4";
    }

    public int addPadding(byte abyte0[], int i)
    {
        int j = abyte0.length - i;
        abyte0[i] = -128;
        for(i++; i < abyte0.length; i++)
            abyte0[i] = 0;

        return j;
    }

    public int padCount(byte abyte0[])
        throws InvalidCipherTextException
    {
        int i;
        for(i = abyte0.length - 1; i > 0 && abyte0[i] == 0; i--);
        if(abyte0[i] != -128)
            throw new InvalidCipherTextException("pad block corrupted");
        else
            return abyte0.length - i;
    }
}
