// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            BlockCipherPadding

public class ZeroBytePadding
    implements BlockCipherPadding
{

    public ZeroBytePadding()
    {
    }

    public void init(SecureRandom securerandom)
        throws IllegalArgumentException
    {
    }

    public String getPaddingName()
    {
        return "ZeroByte";
    }

    public int addPadding(byte abyte0[], int i)
    {
        int j = abyte0.length - i;
        for(; i < abyte0.length; i++)
            abyte0[i] = 0;

        return j;
    }

    public int padCount(byte abyte0[])
        throws InvalidCipherTextException
    {
        int i;
        for(i = abyte0.length; i > 0 && abyte0[i - 1] == 0; i--);
        return abyte0.length - i;
    }
}
