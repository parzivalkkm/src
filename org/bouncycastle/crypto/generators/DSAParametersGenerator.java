// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAValidationParameters;

public class DSAParametersGenerator
{

    public DSAParametersGenerator()
    {
    }

    public void init(int i, int j, SecureRandom securerandom)
    {
        size = i;
        certainty = j;
        random = securerandom;
    }

    private void add(byte abyte0[], byte abyte1[], int i)
    {
        int j = (abyte1[abyte1.length - 1] & 0xff) + i;
        abyte0[abyte1.length - 1] = (byte)j;
        j >>>= 8;
        for(int k = abyte1.length - 2; k >= 0; k--)
        {
            j += abyte1[k] & 0xff;
            abyte0[k] = (byte)j;
            j >>>= 8;
        }

    }

    public DSAParameters generateParameters()
    {
        byte abyte0[] = new byte[20];
        byte abyte1[] = new byte[20];
        byte abyte2[] = new byte[20];
        byte abyte3[] = new byte[20];
        SHA1Digest sha1digest = new SHA1Digest();
        int i = (size - 1) / 160;
        byte abyte4[] = new byte[size / 8];
        BigInteger biginteger = null;
        BigInteger biginteger1 = null;
        Object obj = null;
        int j = 0;
        boolean flag = false;
label0:
        do
        {
            if(!flag)
            {
                do
                {
                    random.nextBytes(abyte0);
                    sha1digest.update(abyte0, 0, abyte0.length);
                    sha1digest.doFinal(abyte1, 0);
                    System.arraycopy(abyte0, 0, abyte2, 0, abyte0.length);
                    add(abyte2, abyte0, 1);
                    sha1digest.update(abyte2, 0, abyte2.length);
                    sha1digest.doFinal(abyte2, 0);
                    for(int k = 0; k != abyte3.length; k++)
                        abyte3[k] = (byte)(abyte1[k] ^ abyte2[k]);

                    abyte3[0] |= 0x80;
                    abyte3[19] |= 1;
                    biginteger = new BigInteger(1, abyte3);
                } while(!biginteger.isProbablePrime(certainty));
                j = 0;
                int l = 2;
                do
                {
                    if(j >= 4096)
                        continue label0;
                    for(int i1 = 0; i1 < i; i1++)
                    {
                        add(abyte1, abyte0, l + i1);
                        sha1digest.update(abyte1, 0, abyte1.length);
                        sha1digest.doFinal(abyte1, 0);
                        System.arraycopy(abyte1, 0, abyte4, abyte4.length - (i1 + 1) * abyte1.length, abyte1.length);
                    }

                    add(abyte1, abyte0, l + i);
                    sha1digest.update(abyte1, 0, abyte1.length);
                    sha1digest.doFinal(abyte1, 0);
                    System.arraycopy(abyte1, abyte1.length - (abyte4.length - i * abyte1.length), abyte4, 0, abyte4.length - i * abyte1.length);
                    abyte4[0] |= 0x80;
                    BigInteger biginteger4 = new BigInteger(1, abyte4);
                    BigInteger biginteger6 = biginteger4.mod(biginteger.multiply(TWO));
                    biginteger1 = biginteger4.subtract(biginteger6.subtract(ONE));
                    if(biginteger1.testBit(size - 1) && biginteger1.isProbablePrime(certainty))
                    {
                        flag = true;
                        continue label0;
                    }
                    j++;
                    l += i + 1;
                } while(true);
            }
            BigInteger biginteger3 = biginteger1.subtract(ONE).divide(biginteger);
            BigInteger biginteger2;
            do
            {
                BigInteger biginteger5;
                do
                    biginteger5 = new BigInteger(size, random);
                while(biginteger5.compareTo(ONE) <= 0 || biginteger5.compareTo(biginteger1.subtract(ONE)) >= 0);
                biginteger2 = biginteger5.modPow(biginteger3, biginteger1);
            } while(biginteger2.compareTo(ONE) <= 0);
            return new DSAParameters(biginteger1, biginteger, biginteger2, new DSAValidationParameters(abyte0, j));
        } while(true);
    }

    private int size;
    private int certainty;
    private SecureRandom random;
    private static final BigInteger ONE = BigInteger.valueOf(1L);
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
