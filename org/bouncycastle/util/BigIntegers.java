// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import java.math.BigInteger;

public final class BigIntegers
{

    public BigIntegers()
    {
    }

    public static byte[] asUnsignedByteArray(BigInteger biginteger)
    {
        byte abyte0[] = biginteger.toByteArray();
        if(abyte0[0] == 0)
        {
            byte abyte1[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
            return abyte1;
        } else
        {
            return abyte0;
        }
    }
}
