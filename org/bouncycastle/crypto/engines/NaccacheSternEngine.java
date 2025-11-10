// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Vector;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.NaccacheSternKeyParameters;
import org.bouncycastle.crypto.params.NaccacheSternPrivateKeyParameters;
import org.bouncycastle.util.Arrays;

public class NaccacheSternEngine
    implements AsymmetricBlockCipher
{

    public NaccacheSternEngine()
    {
        lookup = null;
        debug = false;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forEncryption = flag;
        key = (NaccacheSternKeyParameters)cipherparameters;
        if(!forEncryption)
        {
            if(debug)
                System.out.println("Constructing lookup Array");
            NaccacheSternPrivateKeyParameters naccachesternprivatekeyparameters = (NaccacheSternPrivateKeyParameters)key;
            Vector vector = naccachesternprivatekeyparameters.getSmallPrimes();
            lookup = new Vector[vector.size()];
            for(int i = 0; i < vector.size(); i++)
            {
                BigInteger biginteger = (BigInteger)vector.elementAt(i);
                int j = biginteger.intValue();
                lookup[i] = new Vector();
                lookup[i].addElement(ONE);
                if(debug)
                    System.out.println("Constructing lookup ArrayList for " + j);
                BigInteger biginteger1 = ZERO;
                for(int k = 1; k < j; k++)
                {
                    biginteger1 = biginteger1.add(naccachesternprivatekeyparameters.getPhi_n());
                    BigInteger biginteger2 = biginteger1.divide(biginteger);
                    lookup[i].addElement(naccachesternprivatekeyparameters.getG().modPow(biginteger2, naccachesternprivatekeyparameters.getModulus()));
                }

            }

        }
    }

    public void setDebug(boolean flag)
    {
        debug = flag;
    }

    public int getInputBlockSize()
    {
        if(forEncryption)
            return (key.getLowerSigmaBound() + 7) / 8 - 1;
        else
            return key.getModulus().toByteArray().length;
    }

    public int getOutputBlockSize()
    {
        if(forEncryption)
            return key.getModulus().toByteArray().length;
        else
            return (key.getLowerSigmaBound() + 7) / 8 - 1;
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(key == null)
            throw new IllegalStateException("NaccacheStern engine not initialised");
        if(j > getInputBlockSize() + 1)
            throw new DataLengthException("input too large for Naccache-Stern cipher.\n");
        if(!forEncryption && j < getInputBlockSize())
            throw new InvalidCipherTextException("BlockLength does not match modulus for Naccache-Stern cipher.\n");
        byte abyte1[];
        if(i != 0 || j != abyte0.length)
        {
            abyte1 = new byte[j];
            System.arraycopy(abyte0, i, abyte1, 0, j);
        } else
        {
            abyte1 = abyte0;
        }
        BigInteger biginteger = new BigInteger(1, abyte1);
        if(debug)
            System.out.println("input as BigInteger: " + biginteger);
        byte abyte2[];
        if(forEncryption)
        {
            abyte2 = encrypt(biginteger);
        } else
        {
            Vector vector = new Vector();
            NaccacheSternPrivateKeyParameters naccachesternprivatekeyparameters = (NaccacheSternPrivateKeyParameters)key;
            Vector vector1 = naccachesternprivatekeyparameters.getSmallPrimes();
            for(int k = 0; k < vector1.size(); k++)
            {
                BigInteger biginteger2 = biginteger.modPow(naccachesternprivatekeyparameters.getPhi_n().divide((BigInteger)vector1.elementAt(k)), naccachesternprivatekeyparameters.getModulus());
                Vector vector2 = lookup[k];
                if(lookup[k].size() != ((BigInteger)vector1.elementAt(k)).intValue())
                {
                    if(debug)
                        System.out.println("Prime is " + vector1.elementAt(k) + ", lookup table has size " + vector2.size());
                    throw new InvalidCipherTextException("Error in lookup Array for " + ((BigInteger)vector1.elementAt(k)).intValue() + ": Size mismatch. Expected ArrayList with length " + ((BigInteger)vector1.elementAt(k)).intValue() + " but found ArrayList of length " + lookup[k].size());
                }
                int l = vector2.indexOf(biginteger2);
                if(l == -1)
                {
                    if(debug)
                    {
                        System.out.println("Actual prime is " + vector1.elementAt(k));
                        System.out.println("Decrypted value is " + biginteger2);
                        System.out.println("LookupList for " + vector1.elementAt(k) + " with size " + lookup[k].size() + " is: ");
                        for(int i1 = 0; i1 < lookup[k].size(); i1++)
                            System.out.println(lookup[k].elementAt(i1));

                    }
                    throw new InvalidCipherTextException("Lookup failed");
                }
                vector.addElement(BigInteger.valueOf(l));
            }

            BigInteger biginteger1 = chineseRemainder(vector, vector1);
            abyte2 = biginteger1.toByteArray();
        }
        return abyte2;
    }

    public byte[] encrypt(BigInteger biginteger)
    {
        byte abyte0[] = key.getModulus().toByteArray();
        Arrays.fill(abyte0, (byte)0);
        byte abyte1[] = key.getG().modPow(biginteger, key.getModulus()).toByteArray();
        System.arraycopy(abyte1, 0, abyte0, abyte0.length - abyte1.length, abyte1.length);
        if(debug)
            System.out.println("Encrypted value is:  " + new BigInteger(abyte0));
        return abyte0;
    }

    public byte[] addCryptedBlocks(byte abyte0[], byte abyte1[])
        throws InvalidCipherTextException
    {
        if(forEncryption)
        {
            if(abyte0.length > getOutputBlockSize() || abyte1.length > getOutputBlockSize())
                throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
        } else
        if(abyte0.length > getInputBlockSize() || abyte1.length > getInputBlockSize())
            throw new InvalidCipherTextException("BlockLength too large for simple addition.\n");
        BigInteger biginteger = new BigInteger(1, abyte0);
        BigInteger biginteger1 = new BigInteger(1, abyte1);
        BigInteger biginteger2 = biginteger.multiply(biginteger1);
        biginteger2 = biginteger2.mod(key.getModulus());
        if(debug)
        {
            System.out.println("c(m1) as BigInteger:....... " + biginteger);
            System.out.println("c(m2) as BigInteger:....... " + biginteger1);
            System.out.println("c(m1)*c(m2)%n = c(m1+m2)%n: " + biginteger2);
        }
        byte abyte2[] = key.getModulus().toByteArray();
        Arrays.fill(abyte2, (byte)0);
        System.arraycopy(biginteger2.toByteArray(), 0, abyte2, abyte2.length - biginteger2.toByteArray().length, biginteger2.toByteArray().length);
        return abyte2;
    }

    public byte[] processData(byte abyte0[])
        throws InvalidCipherTextException
    {
        if(debug)
            System.out.println();
        if(abyte0.length > getInputBlockSize())
        {
            int i = getInputBlockSize();
            int j = getOutputBlockSize();
            if(debug)
            {
                System.out.println("Input blocksize is:  " + i + " bytes");
                System.out.println("Output blocksize is: " + j + " bytes");
                System.out.println("Data has length:.... " + abyte0.length + " bytes");
            }
            int k = 0;
            int l = 0;
            byte abyte1[] = new byte[(abyte0.length / i + 1) * j];
            while(k < abyte0.length) 
            {
                byte abyte2[];
                if(k + i < abyte0.length)
                {
                    abyte2 = processBlock(abyte0, k, i);
                    k += i;
                } else
                {
                    abyte2 = processBlock(abyte0, k, abyte0.length - k);
                    k += abyte0.length - k;
                }
                if(debug)
                    System.out.println("new datapos is " + k);
                if(abyte2 != null)
                {
                    System.arraycopy(abyte2, 0, abyte1, l, abyte2.length);
                    l += abyte2.length;
                } else
                {
                    if(debug)
                        System.out.println("cipher returned null");
                    throw new InvalidCipherTextException("cipher returned null");
                }
            }
            byte abyte3[] = new byte[l];
            System.arraycopy(abyte1, 0, abyte3, 0, l);
            if(debug)
                System.out.println("returning " + abyte3.length + " bytes");
            return abyte3;
        }
        if(debug)
            System.out.println("data size is less then input block size, processing directly");
        return processBlock(abyte0, 0, abyte0.length);
    }

    private static BigInteger chineseRemainder(Vector vector, Vector vector1)
    {
        BigInteger biginteger = ZERO;
        BigInteger biginteger1 = ONE;
        for(int i = 0; i < vector1.size(); i++)
            biginteger1 = biginteger1.multiply((BigInteger)vector1.elementAt(i));

        for(int j = 0; j < vector1.size(); j++)
        {
            BigInteger biginteger2 = (BigInteger)vector1.elementAt(j);
            BigInteger biginteger3 = biginteger1.divide(biginteger2);
            BigInteger biginteger4 = biginteger3.modInverse(biginteger2);
            BigInteger biginteger5 = biginteger3.multiply(biginteger4);
            biginteger5 = biginteger5.multiply((BigInteger)vector.elementAt(j));
            biginteger = biginteger.add(biginteger5);
        }

        return biginteger.mod(biginteger1);
    }

    private boolean forEncryption;
    private NaccacheSternKeyParameters key;
    private Vector lookup[];
    private boolean debug;
    private static BigInteger ZERO = BigInteger.valueOf(0L);
    private static BigInteger ONE = BigInteger.valueOf(1L);

}
