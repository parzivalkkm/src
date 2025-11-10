// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            BlockCipherPadding

public class TBCPadding
    implements BlockCipherPadding
{

    public TBCPadding()
    {
    }

    public void init(SecureRandom securerandom)
        throws IllegalArgumentException
    {
    }

    public String getPaddingName()
    {
        return "TBC";
    }

    public int addPadding(byte abyte0[], int i)
    {
        int j = abyte0.length - i;
        byte byte0;
        if(i > 0)
            byte0 = (byte)((abyte0[i - 1] & 1) != 0 ? 0 : 255);
        else
            byte0 = (byte)((abyte0[abyte0.length - 1] & 1) != 0 ? 0 : 255);
        for(; i < abyte0.length; i++)
            abyte0[i] = byte0;

        return j;
    }

    public int padCount(byte abyte0[])
        throws InvalidCipherTextException
    {
        byte byte0 = abyte0[abyte0.length - 1];
        int i;
        for(i = abyte0.length - 1; i > 0 && abyte0[i - 1] == byte0; i--);
        return abyte0.length - i;
    }
}
