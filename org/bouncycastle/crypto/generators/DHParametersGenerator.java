// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.DHParameters;

// Referenced classes of package org.bouncycastle.crypto.generators:
//            DHParametersHelper

public class DHParametersGenerator
{

    public DHParametersGenerator()
    {
    }

    public void init(int i, int j, SecureRandom securerandom)
    {
        size = i;
        certainty = j;
        random = securerandom;
    }

    public DHParameters generateParameters()
    {
        BigInteger abiginteger[] = DHParametersHelper.generateSafePrimes(size, certainty, random);
        BigInteger biginteger = abiginteger[0];
        BigInteger biginteger1 = abiginteger[1];
        BigInteger biginteger2 = DHParametersHelper.selectGenerator(biginteger, biginteger1, random);
        return new DHParameters(biginteger, biginteger2, biginteger1, TWO, null);
    }

    private int size;
    private int certainty;
    private SecureRandom random;
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
