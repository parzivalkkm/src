// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.util.Arrays;

public class DSAValidationParameters
{

    public DSAValidationParameters(byte abyte0[], int i)
    {
        seed = abyte0;
        counter = i;
    }

    public int getCounter()
    {
        return counter;
    }

    public byte[] getSeed()
    {
        return seed;
    }

    public int hashCode()
    {
        return counter ^ Arrays.hashCode(seed);
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DSAValidationParameters))
            return false;
        DSAValidationParameters dsavalidationparameters = (DSAValidationParameters)obj;
        if(dsavalidationparameters.counter != counter)
            return false;
        else
            return Arrays.areEqual(seed, dsavalidationparameters.seed);
    }

    private byte seed[];
    private int counter;
}
