// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.params.GOST3410Parameters;
import org.bouncycastle.crypto.params.GOST3410ValidationParameters;

public class GOST3410ParametersGenerator
{

    public GOST3410ParametersGenerator()
    {
    }

    public void init(int i, int j, SecureRandom securerandom)
    {
        size = i;
        typeproc = j;
        init_random = securerandom;
    }

    private int procedure_A(int i, int j, BigInteger abiginteger[], int k)
    {
        BigInteger biginteger;
        BigInteger biginteger1;
        BigInteger abiginteger1[];
        int ai[];
        int l;
        BigInteger abiginteger2[];
        int j1;
        int k1;
        for(; i < 0 || i > 0x10000; i = init_random.nextInt() / 32768);
        for(; j < 0 || j > 0x10000 || j / 2 == 0; j = init_random.nextInt() / 32768 + 1);
        biginteger = new BigInteger(Integer.toString(j));
        biginteger1 = new BigInteger("19381");
        abiginteger1 = new BigInteger[1];
        abiginteger1[0] = new BigInteger(Integer.toString(i));
        ai = new int[1];
        ai[0] = k;
        l = 0;
        for(int i1 = 0; ai[i1] >= 17; i1++)
        {
            int ai1[] = new int[ai.length + 1];
            System.arraycopy(ai, 0, ai1, 0, ai.length);
            ai = new int[ai1.length];
            System.arraycopy(ai1, 0, ai, 0, ai1.length);
            ai[i1 + 1] = ai[i1] / 2;
            l = i1 + 1;
        }

        abiginteger2 = new BigInteger[l + 1];
        abiginteger2[l] = new BigInteger("8003", 16);
        j1 = l - 1;
        k1 = 0;
_L2:
        if(k1 >= l)
            break; /* Loop/switch isn't completed */
        int l1 = ai[j1] / 16;
        do
        {
            BigInteger abiginteger3[] = new BigInteger[abiginteger1.length];
            System.arraycopy(abiginteger1, 0, abiginteger3, 0, abiginteger1.length);
            abiginteger1 = new BigInteger[l1 + 1];
            System.arraycopy(abiginteger3, 0, abiginteger1, 0, abiginteger3.length);
            for(int i2 = 0; i2 < l1; i2++)
                abiginteger1[i2 + 1] = abiginteger1[i2].multiply(biginteger1).add(biginteger).mod(TWO.pow(16));

            BigInteger biginteger2 = new BigInteger("0");
            for(int j2 = 0; j2 < l1; j2++)
                biginteger2 = biginteger2.add(abiginteger1[j2].multiply(TWO.pow(16 * j2)));

            abiginteger1[0] = abiginteger1[l1];
            BigInteger biginteger3 = TWO.pow(ai[j1] - 1).divide(abiginteger2[j1 + 1]).add(TWO.pow(ai[j1] - 1).multiply(biginteger2).divide(abiginteger2[j1 + 1].multiply(TWO.pow(16 * l1))));
            if(biginteger3.mod(TWO).compareTo(ONE) == 0)
                biginteger3 = biginteger3.add(ONE);
            int k2 = 0;
            do
            {
                abiginteger2[j1] = abiginteger2[j1 + 1].multiply(biginteger3.add(BigInteger.valueOf(k2))).add(ONE);
                if(abiginteger2[j1].compareTo(TWO.pow(ai[j1])) == 1)
                    break;
label0:
                {
                    if(TWO.modPow(abiginteger2[j1 + 1].multiply(biginteger3.add(BigInteger.valueOf(k2))), abiginteger2[j1]).compareTo(ONE) == 0 && TWO.modPow(biginteger3.add(BigInteger.valueOf(k2)), abiginteger2[j1]).compareTo(ONE) != 0)
                    {
                        j1--;
                        break label0;
                    }
                    k2 += 2;
                }
            } while(true);
        } while(true);
        if(j1 < 0)
        {
            abiginteger[0] = abiginteger2[0];
            abiginteger[1] = abiginteger2[1];
            return abiginteger1[0].intValue();
        }
        k1++;
        if(true) goto _L2; else goto _L1
_L1:
        return abiginteger1[0].intValue();
    }

    private long procedure_Aa(long l, long l1, BigInteger abiginteger[], int i)
    {
        BigInteger biginteger;
        BigInteger biginteger1;
        BigInteger abiginteger1[];
        int ai[];
        int j;
        BigInteger abiginteger2[];
        int i1;
        int j1;
        for(; l < 0L || l > 0x100000000L; l = init_random.nextInt() * 2);
        for(; l1 < 0L || l1 > 0x100000000L || l1 / 2L == 0L; l1 = init_random.nextInt() * 2 + 1);
        biginteger = new BigInteger(Long.toString(l1));
        biginteger1 = new BigInteger("97781173");
        abiginteger1 = new BigInteger[1];
        abiginteger1[0] = new BigInteger(Long.toString(l));
        ai = new int[1];
        ai[0] = i;
        j = 0;
        for(int k = 0; ai[k] >= 33; k++)
        {
            int ai1[] = new int[ai.length + 1];
            System.arraycopy(ai, 0, ai1, 0, ai.length);
            ai = new int[ai1.length];
            System.arraycopy(ai1, 0, ai, 0, ai1.length);
            ai[k + 1] = ai[k] / 2;
            j = k + 1;
        }

        abiginteger2 = new BigInteger[j + 1];
        abiginteger2[j] = new BigInteger("8000000B", 16);
        i1 = j - 1;
        j1 = 0;
_L2:
        if(j1 >= j)
            break; /* Loop/switch isn't completed */
        int k1 = ai[i1] / 32;
        do
        {
            BigInteger abiginteger3[] = new BigInteger[abiginteger1.length];
            System.arraycopy(abiginteger1, 0, abiginteger3, 0, abiginteger1.length);
            abiginteger1 = new BigInteger[k1 + 1];
            System.arraycopy(abiginteger3, 0, abiginteger1, 0, abiginteger3.length);
            for(int i2 = 0; i2 < k1; i2++)
                abiginteger1[i2 + 1] = abiginteger1[i2].multiply(biginteger1).add(biginteger).mod(TWO.pow(32));

            BigInteger biginteger2 = new BigInteger("0");
            for(int j2 = 0; j2 < k1; j2++)
                biginteger2 = biginteger2.add(abiginteger1[j2].multiply(TWO.pow(32 * j2)));

            abiginteger1[0] = abiginteger1[k1];
            BigInteger biginteger3 = TWO.pow(ai[i1] - 1).divide(abiginteger2[i1 + 1]).add(TWO.pow(ai[i1] - 1).multiply(biginteger2).divide(abiginteger2[i1 + 1].multiply(TWO.pow(32 * k1))));
            if(biginteger3.mod(TWO).compareTo(ONE) == 0)
                biginteger3 = biginteger3.add(ONE);
            int k2 = 0;
            do
            {
                abiginteger2[i1] = abiginteger2[i1 + 1].multiply(biginteger3.add(BigInteger.valueOf(k2))).add(ONE);
                if(abiginteger2[i1].compareTo(TWO.pow(ai[i1])) == 1)
                    break;
label0:
                {
                    if(TWO.modPow(abiginteger2[i1 + 1].multiply(biginteger3.add(BigInteger.valueOf(k2))), abiginteger2[i1]).compareTo(ONE) == 0 && TWO.modPow(biginteger3.add(BigInteger.valueOf(k2)), abiginteger2[i1]).compareTo(ONE) != 0)
                    {
                        i1--;
                        break label0;
                    }
                    k2 += 2;
                }
            } while(true);
        } while(true);
        if(i1 < 0)
        {
            abiginteger[0] = abiginteger2[0];
            abiginteger[1] = abiginteger2[1];
            return abiginteger1[0].longValue();
        }
        j1++;
        if(true) goto _L2; else goto _L1
_L1:
        return abiginteger1[0].longValue();
    }

    private void procedure_B(int i, int j, BigInteger abiginteger[])
    {
        BigInteger biginteger;
        BigInteger biginteger1;
        BigInteger biginteger3;
        BigInteger biginteger4;
        BigInteger abiginteger2[];
        char c;
        for(; i < 0 || i > 0x10000; i = init_random.nextInt() / 32768);
        for(; j < 0 || j > 0x10000 || j / 2 == 0; j = init_random.nextInt() / 32768 + 1);
        BigInteger abiginteger1[] = new BigInteger[2];
        biginteger = null;
        biginteger1 = null;
        Object obj = null;
        biginteger3 = new BigInteger(Integer.toString(j));
        biginteger4 = new BigInteger("19381");
        i = procedure_A(i, j, abiginteger1, 256);
        biginteger = abiginteger1[0];
        i = procedure_A(i, j, abiginteger1, 512);
        biginteger1 = abiginteger1[0];
        abiginteger2 = new BigInteger[65];
        abiginteger2[0] = new BigInteger(Integer.toString(i));
        c = '\u0400';
_L2:
        for(int k = 0; k < 64; k++)
            abiginteger2[k + 1] = abiginteger2[k].multiply(biginteger4).add(biginteger3).mod(TWO.pow(16));

        BigInteger biginteger5 = new BigInteger("0");
        for(int l = 0; l < 64; l++)
            biginteger5 = biginteger5.add(abiginteger2[l].multiply(TWO.pow(16 * l)));

        abiginteger2[0] = abiginteger2[64];
        BigInteger biginteger6 = TWO.pow(c - 1).divide(biginteger.multiply(biginteger1)).add(TWO.pow(c - 1).multiply(biginteger5).divide(biginteger.multiply(biginteger1).multiply(TWO.pow(1024))));
        if(biginteger6.mod(TWO).compareTo(ONE) == 0)
            biginteger6 = biginteger6.add(ONE);
        int i1 = 0;
        do
        {
            BigInteger biginteger2 = biginteger.multiply(biginteger1).multiply(biginteger6.add(BigInteger.valueOf(i1))).add(ONE);
            if(biginteger2.compareTo(TWO.pow(c)) == 1)
                continue;
            if(TWO.modPow(biginteger.multiply(biginteger1).multiply(biginteger6.add(BigInteger.valueOf(i1))), biginteger2).compareTo(ONE) == 0 && TWO.modPow(biginteger.multiply(biginteger6.add(BigInteger.valueOf(i1))), biginteger2).compareTo(ONE) != 0)
            {
                abiginteger[0] = biginteger2;
                abiginteger[1] = biginteger;
                return;
            }
            i1 += 2;
        } while(true);
        if(true) goto _L2; else goto _L1
_L1:
    }

    private void procedure_Bb(long l, long l1, BigInteger abiginteger[])
    {
        BigInteger biginteger;
        BigInteger biginteger1;
        BigInteger biginteger3;
        BigInteger biginteger4;
        BigInteger abiginteger2[];
        char c;
        for(; l < 0L || l > 0x100000000L; l = init_random.nextInt() * 2);
        for(; l1 < 0L || l1 > 0x100000000L || l1 / 2L == 0L; l1 = init_random.nextInt() * 2 + 1);
        BigInteger abiginteger1[] = new BigInteger[2];
        biginteger = null;
        biginteger1 = null;
        Object obj = null;
        biginteger3 = new BigInteger(Long.toString(l1));
        biginteger4 = new BigInteger("97781173");
        l = procedure_Aa(l, l1, abiginteger1, 256);
        biginteger = abiginteger1[0];
        l = procedure_Aa(l, l1, abiginteger1, 512);
        biginteger1 = abiginteger1[0];
        abiginteger2 = new BigInteger[33];
        abiginteger2[0] = new BigInteger(Long.toString(l));
        c = '\u0400';
_L2:
        for(int i = 0; i < 32; i++)
            abiginteger2[i + 1] = abiginteger2[i].multiply(biginteger4).add(biginteger3).mod(TWO.pow(32));

        BigInteger biginteger5 = new BigInteger("0");
        for(int j = 0; j < 32; j++)
            biginteger5 = biginteger5.add(abiginteger2[j].multiply(TWO.pow(32 * j)));

        abiginteger2[0] = abiginteger2[32];
        BigInteger biginteger6 = TWO.pow(c - 1).divide(biginteger.multiply(biginteger1)).add(TWO.pow(c - 1).multiply(biginteger5).divide(biginteger.multiply(biginteger1).multiply(TWO.pow(1024))));
        if(biginteger6.mod(TWO).compareTo(ONE) == 0)
            biginteger6 = biginteger6.add(ONE);
        int k = 0;
        do
        {
            BigInteger biginteger2 = biginteger.multiply(biginteger1).multiply(biginteger6.add(BigInteger.valueOf(k))).add(ONE);
            if(biginteger2.compareTo(TWO.pow(c)) == 1)
                continue;
            if(TWO.modPow(biginteger.multiply(biginteger1).multiply(biginteger6.add(BigInteger.valueOf(k))), biginteger2).compareTo(ONE) == 0 && TWO.modPow(biginteger.multiply(biginteger6.add(BigInteger.valueOf(k))), biginteger2).compareTo(ONE) != 0)
            {
                abiginteger[0] = biginteger2;
                abiginteger[1] = biginteger;
                return;
            }
            k += 2;
        } while(true);
        if(true) goto _L2; else goto _L1
_L1:
    }

    private BigInteger procedure_C(BigInteger biginteger, BigInteger biginteger1)
    {
        BigInteger biginteger2 = biginteger.subtract(ONE);
        BigInteger biginteger3 = biginteger2.divide(biginteger1);
        int i = biginteger.bitLength();
        BigInteger biginteger5;
        do
        {
            BigInteger biginteger4;
            do
                biginteger4 = new BigInteger(i, init_random);
            while(biginteger4.compareTo(ONE) <= 0 || biginteger4.compareTo(biginteger2) >= 0);
            biginteger5 = biginteger4.modPow(biginteger3, biginteger);
        } while(biginteger5.compareTo(ONE) == 0);
        return biginteger5;
    }

    public GOST3410Parameters generateParameters()
    {
        BigInteger abiginteger[] = new BigInteger[2];
        BigInteger biginteger = null;
        BigInteger biginteger1 = null;
        BigInteger biginteger2 = null;
        if(typeproc == 1)
        {
            int i = init_random.nextInt();
            int j = init_random.nextInt();
            switch(size)
            {
            case 512: 
                procedure_A(i, j, abiginteger, 512);
                break;

            case 1024: 
                procedure_B(i, j, abiginteger);
                break;

            default:
                throw new IllegalArgumentException("Ooops! key size 512 or 1024 bit.");
            }
            biginteger1 = abiginteger[0];
            biginteger = abiginteger[1];
            biginteger2 = procedure_C(biginteger1, biginteger);
            return new GOST3410Parameters(biginteger1, biginteger, biginteger2, new GOST3410ValidationParameters(i, j));
        }
        long l = init_random.nextLong();
        long l1 = init_random.nextLong();
        switch(size)
        {
        case 512: 
            procedure_Aa(l, l1, abiginteger, 512);
            break;

        case 1024: 
            procedure_Bb(l, l1, abiginteger);
            break;

        default:
            throw new IllegalStateException("Ooops! key size 512 or 1024 bit.");
        }
        biginteger1 = abiginteger[0];
        biginteger = abiginteger[1];
        biginteger2 = procedure_C(biginteger1, biginteger);
        return new GOST3410Parameters(biginteger1, biginteger, biginteger2, new GOST3410ValidationParameters(l, l1));
    }

    private int size;
    private int typeproc;
    private SecureRandom init_random;
    private static final BigInteger ONE = BigInteger.valueOf(1L);
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
