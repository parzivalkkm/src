// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.io.PrintStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Vector;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class NaccacheSternKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public NaccacheSternKeyPairGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (NaccacheSternKeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        int i = param.getStrength();
        SecureRandom securerandom = param.getRandom();
        int j = param.getCertainty();
        boolean flag = param.isDebug();
        if(flag)
            System.out.println("Fetching first " + param.getCntSmallPrimes() + " primes.");
        Vector vector = findFirstPrimes(param.getCntSmallPrimes());
        vector = permuteList(vector, securerandom);
        BigInteger biginteger = ONE;
        BigInteger biginteger1 = ONE;
        for(int k = 0; k < vector.size() / 2; k++)
            biginteger = biginteger.multiply((BigInteger)vector.elementAt(k));

        for(int l = vector.size() / 2; l < vector.size(); l++)
            biginteger1 = biginteger1.multiply((BigInteger)vector.elementAt(l));

        BigInteger biginteger2 = biginteger.multiply(biginteger1);
        int i1 = i - biginteger2.bitLength() - 48;
        BigInteger biginteger3 = generatePrime(i1 / 2 + 1, j, securerandom);
        BigInteger biginteger4 = generatePrime(i1 / 2 + 1, j, securerandom);
        long l1 = 0L;
        if(flag)
            System.out.println("generating p and q");
        BigInteger biginteger9 = biginteger3.multiply(biginteger).shiftLeft(1);
        BigInteger biginteger10 = biginteger4.multiply(biginteger1).shiftLeft(1);
        BigInteger biginteger5;
        BigInteger biginteger6;
        BigInteger biginteger7;
        BigInteger biginteger8;
        do
        {
            do
            {
                do
                {
                    l1++;
                    biginteger5 = generatePrime(24, j, securerandom);
                    biginteger7 = biginteger5.multiply(biginteger9).add(ONE);
                } while(!biginteger7.isProbablePrime(j));
                do
                {
                    do
                        biginteger6 = generatePrime(24, j, securerandom);
                    while(biginteger5.equals(biginteger6));
                    biginteger8 = biginteger6.multiply(biginteger10).add(ONE);
                } while(!biginteger8.isProbablePrime(j));
            } while(!biginteger2.gcd(biginteger5.multiply(biginteger6)).equals(ONE));
            if(biginteger7.multiply(biginteger8).bitLength() >= i)
                break;
            if(flag)
                System.out.println("key size too small. Should be " + i + " but is actually " + biginteger7.multiply(biginteger8).bitLength());
        } while(true);
        if(flag)
            System.out.println("needed " + l1 + " tries to generate p and q.");
        BigInteger biginteger11 = biginteger7.multiply(biginteger8);
        BigInteger biginteger12 = biginteger7.subtract(ONE).multiply(biginteger8.subtract(ONE));
        l1 = 0L;
        if(flag)
            System.out.println("generating g");
        BigInteger biginteger14;
        do
        {
            boolean flag1;
            do
            {
                Vector vector1 = new Vector();
                for(int j1 = 0; j1 != vector.size(); j1++)
                {
                    BigInteger biginteger15 = (BigInteger)vector.elementAt(j1);
                    BigInteger biginteger16 = biginteger12.divide(biginteger15);
                    BigInteger biginteger13;
                    do
                    {
                        l1++;
                        biginteger13 = new BigInteger(i, j, securerandom);
                    } while(biginteger13.modPow(biginteger16, biginteger11).equals(ONE));
                    vector1.addElement(biginteger13);
                }

                biginteger14 = ONE;
                for(int k1 = 0; k1 < vector.size(); k1++)
                    biginteger14 = biginteger14.multiply(((BigInteger)vector1.elementAt(k1)).modPow(biginteger2.divide((BigInteger)vector.elementAt(k1)), biginteger11)).mod(biginteger11);

                flag1 = false;
                int i2 = 0;
                do
                {
                    if(i2 >= vector.size())
                        break;
                    if(biginteger14.modPow(biginteger12.divide((BigInteger)vector.elementAt(i2)), biginteger11).equals(ONE))
                    {
                        if(flag)
                            System.out.println("g has order phi(n)/" + vector.elementAt(i2) + "\n g: " + biginteger14);
                        flag1 = true;
                        break;
                    }
                    i2++;
                } while(true);
            } while(flag1);
            if(biginteger14.modPow(biginteger12.divide(BigInteger.valueOf(4L)), biginteger11).equals(ONE))
            {
                if(flag)
                    System.out.println("g has order phi(n)/4\n g:" + biginteger14);
                continue;
            }
            if(biginteger14.modPow(biginteger12.divide(biginteger5), biginteger11).equals(ONE))
            {
                if(flag)
                    System.out.println("g has order phi(n)/p'\n g: " + biginteger14);
                continue;
            }
            if(biginteger14.modPow(biginteger12.divide(biginteger6), biginteger11).equals(ONE))
            {
                if(flag)
                    System.out.println("g has order phi(n)/q'\n g: " + biginteger14);
                continue;
            }
            if(biginteger14.modPow(biginteger12.divide(biginteger3), biginteger11).equals(ONE))
            {
                if(flag)
                    System.out.println("g has order phi(n)/a\n g: " + biginteger14);
                continue;
            }
            if(!biginteger14.modPow(biginteger12.divide(biginteger4), biginteger11).equals(ONE))
                break;
            if(flag)
                System.out.println("g has order phi(n)/b\n g: " + biginteger14);
        } while(true);
        if(flag)
        {
            System.out.println("needed " + l1 + " tries to generate g");
            System.out.println();
            System.out.println("found new NaccacheStern cipher variables:");
            System.out.println("smallPrimes: " + vector);
            System.out.println("sigma:...... " + biginteger2 + " (" + biginteger2.bitLength() + " bits)");
            System.out.println("a:.......... " + biginteger3);
            System.out.println("b:.......... " + biginteger4);
            System.out.println("p':......... " + biginteger5);
            System.out.println("q':......... " + biginteger6);
            System.out.println("p:.......... " + biginteger7);
            System.out.println("q:.......... " + biginteger8);
            System.out.println("n:.......... " + biginteger11);
            System.out.println("phi(n):..... " + biginteger12);
            System.out.println("g:.......... " + biginteger14);
            System.out.println();
        }
        return new AsymmetricCipherKeyPair(new NaccacheSternKeyParameters(false, biginteger14, biginteger11, biginteger2.bitLength()), new NaccacheSternPrivateKeyParameters(biginteger14, biginteger11, biginteger2.bitLength(), vector, biginteger12));
    }

    private static BigInteger generatePrime(int i, int j, SecureRandom securerandom)
    {
        BigInteger biginteger;
        for(biginteger = new BigInteger(i, j, securerandom); biginteger.bitLength() != i; biginteger = new BigInteger(i, j, securerandom));
        return biginteger;
    }

    private static Vector permuteList(Vector vector, SecureRandom securerandom)
    {
        Vector vector1 = new Vector();
        Vector vector2 = new Vector();
        for(int i = 0; i < vector.size(); i++)
            vector2.addElement(vector.elementAt(i));

        vector1.addElement(vector2.elementAt(0));
        vector2.removeElementAt(0);
        for(; vector2.size() != 0; vector2.removeElementAt(0))
            vector1.insertElementAt(vector2.elementAt(0), getInt(securerandom, vector1.size() + 1));

        return vector1;
    }

    private static int getInt(SecureRandom securerandom, int i)
    {
        if((i & -i) == i)
            return (int)((long)i * (long)(securerandom.nextInt() & 0x7fffffff) >> 31);
        int j;
        int k;
        do
        {
            j = securerandom.nextInt() & 0x7fffffff;
            k = j % i;
        } while((j - k) + (i - 1) < 0);
        return k;
    }

    private static Vector findFirstPrimes(int i)
    {
        Vector vector = new Vector(i);
        for(int j = 0; j != i; j++)
            vector.addElement(BigInteger.valueOf(smallPrimes[j]));

        return vector;
    }

    private static int smallPrimes[] = {
        3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 
        37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 
        79, 83, 89, 97, 101, 103, 107, 109, 113, 127, 
        131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 
        181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 
        239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 
        293, 307, 311, 313, 317, 331, 337, 347, 349, 353, 
        359, 367, 373, 379, 383, 389, 397, 401, 409, 419, 
        421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 
        479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 
        557
    };
    private NaccacheSternKeyGenerationParameters param;
    private static final BigInteger ONE = BigInteger.valueOf(1L);

}
