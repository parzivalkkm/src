// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.params.ElGamalParameters;

// Referenced classes of package org.bouncycastle.crypto.generators:
//            DHParametersHelper

public class ElGamalParametersGenerator
{

    public ElGamalParametersGenerator()
    {
    }

    public void init(int i, int j, SecureRandom securerandom)
    {
        size = i;
        certainty = j;
        random = securerandom;
    }

    public ElGamalParameters generateParameters()
    {
        java.math.BigInteger abiginteger[] = DHParametersHelper.generateSafePrimes(size, certainty, random);
        java.math.BigInteger biginteger = abiginteger[0];
        java.math.BigInteger biginteger1 = abiginteger[1];
        java.math.BigInteger biginteger2 = DHParametersHelper.selectGenerator(biginteger, biginteger1, random);
        return new ElGamalParameters(biginteger, biginteger2);
    }

    private int size;
    private int certainty;
    private SecureRandom random;
}
