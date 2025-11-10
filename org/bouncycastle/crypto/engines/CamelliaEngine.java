// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class CamelliaEngine
    implements BlockCipher
{

    public CamelliaEngine()
    {
        for(int i = 0; i != 256; i++)
        {
            SBOX2[i] = lRot8(SBOX1[i], 1);
            SBOX3[i] = lRot8(SBOX1[i], 7);
            SBOX4[i] = SBOX1[lRot8((byte)i, 1) & 0xff];
        }

    }

    private void setKey(boolean flag, byte abyte0[])
    {
        long l;
        long l1;
        long l2;
        long l3;
        switch(abyte0.length)
        {
        case 16: // '\020'
            _keyIs128 = true;
            l = bytesToWord(abyte0, 0);
            l1 = bytesToWord(abyte0, 8);
            l2 = 0L;
            l3 = 0L;
            break;

        case 24: // '\030'
            l = bytesToWord(abyte0, 0);
            l1 = bytesToWord(abyte0, 8);
            l2 = bytesToWord(abyte0, 16);
            l3 = ~bytesToWord(abyte0, 16);
            _keyIs128 = false;
            break;

        case 32: // ' '
            l = bytesToWord(abyte0, 0);
            l1 = bytesToWord(abyte0, 8);
            l2 = bytesToWord(abyte0, 16);
            l3 = bytesToWord(abyte0, 24);
            _keyIs128 = false;
            break;

        default:
            throw new IllegalArgumentException("only a key sizes of 128/192/256 are acceptable.");
        }
        long l4 = l ^ l2;
        long l6 = l1 ^ l3;
        l6 ^= f(l4, 0xa09e667f3bcc908bL);
        l4 ^= f(l6, 0xb67ae8584caa73b2L);
        l4 ^= l;
        l6 ^= l1;
        l6 ^= f(l4, 0xc6ef372fe94f82beL);
        l4 ^= f(l6, 0x54ff53a5f1d36f1cL);
        long l8 = l4;
        long l9 = l6;
        if(_keyIs128)
        {
            if(flag)
            {
                _kw1 = l;
                _kw2 = l1;
                _kw3 = lRot128high(l8, l9, 111);
                _kw4 = lRot128low(l8, l9, 111);
                _k1 = l8;
                _k2 = l9;
                _k3 = lRot128high(l, l1, 15);
                _k4 = lRot128low(l, l1, 15);
                _k5 = lRot128high(l8, l9, 15);
                _k6 = lRot128low(l8, l9, 15);
                _k7 = lRot128high(l, l1, 45);
                _k8 = lRot128low(l, l1, 45);
                _k9 = lRot128high(l8, l9, 45);
                _k10 = lRot128low(l, l1, 60);
                _k11 = lRot128high(l8, l9, 60);
                _k12 = lRot128low(l8, l9, 60);
                _k13 = lRot128high(l, l1, 94);
                _k14 = lRot128low(l, l1, 94);
                _k15 = lRot128high(l8, l9, 94);
                _k16 = lRot128low(l8, l9, 94);
                _k17 = lRot128high(l, l1, 111);
                _k18 = lRot128low(l, l1, 111);
                _ke1 = lRot128high(l8, l9, 30);
                _ke2 = lRot128low(l8, l9, 30);
                _ke3 = lRot128high(l, l1, 77);
                _ke4 = lRot128low(l, l1, 77);
            } else
            {
                _kw3 = l;
                _kw4 = l1;
                _kw1 = lRot128high(l8, l9, 111);
                _kw2 = lRot128low(l8, l9, 111);
                _k18 = l8;
                _k17 = l9;
                _k16 = lRot128high(l, l1, 15);
                _k15 = lRot128low(l, l1, 15);
                _k14 = lRot128high(l8, l9, 15);
                _k13 = lRot128low(l8, l9, 15);
                _k12 = lRot128high(l, l1, 45);
                _k11 = lRot128low(l, l1, 45);
                _k10 = lRot128high(l8, l9, 45);
                _k9 = lRot128low(l, l1, 60);
                _k8 = lRot128high(l8, l9, 60);
                _k7 = lRot128low(l8, l9, 60);
                _k6 = lRot128high(l, l1, 94);
                _k5 = lRot128low(l, l1, 94);
                _k4 = lRot128high(l8, l9, 94);
                _k3 = lRot128low(l8, l9, 94);
                _k2 = lRot128high(l, l1, 111);
                _k1 = lRot128low(l, l1, 111);
                _ke4 = lRot128high(l8, l9, 30);
                _ke3 = lRot128low(l8, l9, 30);
                _ke2 = lRot128high(l, l1, 77);
                _ke1 = lRot128low(l, l1, 77);
            }
        } else
        {
            long l5 = l8 ^ l2;
            long l7 = l9 ^ l3;
            l7 ^= f(l5, 0x10e527fade682d1dL);
            l5 ^= f(l7, 0xb05688c2b3e6c1fdL);
            long l10 = l5;
            long l11 = l7;
            if(flag)
            {
                _kw1 = l;
                _kw2 = l1;
                _k1 = l10;
                _k2 = l11;
                _k3 = lRot128high(l2, l3, 15);
                _k4 = lRot128low(l2, l3, 15);
                _k5 = lRot128high(l8, l9, 15);
                _k6 = lRot128low(l8, l9, 15);
                _ke1 = lRot128high(l2, l3, 30);
                _ke2 = lRot128low(l2, l3, 30);
                _k7 = lRot128high(l10, l11, 30);
                _k8 = lRot128low(l10, l11, 30);
                _k9 = lRot128high(l, l1, 45);
                _k10 = lRot128low(l, l1, 45);
                _k11 = lRot128high(l8, l9, 45);
                _k12 = lRot128low(l8, l9, 45);
                _ke3 = lRot128high(l, l1, 60);
                _ke4 = lRot128low(l, l1, 60);
                _k13 = lRot128high(l2, l3, 60);
                _k14 = lRot128low(l2, l3, 60);
                _k15 = lRot128high(l10, l11, 60);
                _k16 = lRot128low(l10, l11, 60);
                _k17 = lRot128high(l, l1, 77);
                _k18 = lRot128low(l, l1, 77);
                _ke5 = lRot128high(l8, l9, 77);
                _ke6 = lRot128low(l8, l9, 77);
                _k19 = lRot128high(l2, l3, 94);
                _k20 = lRot128low(l2, l3, 94);
                _k21 = lRot128high(l8, l9, 94);
                _k22 = lRot128low(l8, l9, 94);
                _k23 = lRot128high(l, l1, 111);
                _k24 = lRot128low(l, l1, 111);
                _kw3 = lRot128high(l10, l11, 111);
                _kw4 = lRot128low(l10, l11, 111);
            } else
            {
                _kw3 = l;
                _kw4 = l1;
                _kw1 = lRot128high(l10, l11, 111);
                _kw2 = lRot128low(l10, l11, 111);
                _k24 = l10;
                _k23 = l11;
                _k22 = lRot128high(l2, l3, 15);
                _k21 = lRot128low(l2, l3, 15);
                _k20 = lRot128high(l8, l9, 15);
                _k19 = lRot128low(l8, l9, 15);
                _k18 = lRot128high(l10, l11, 30);
                _k17 = lRot128low(l10, l11, 30);
                _k16 = lRot128high(l, l1, 45);
                _k15 = lRot128low(l, l1, 45);
                _k14 = lRot128high(l8, l9, 45);
                _k13 = lRot128low(l8, l9, 45);
                _k12 = lRot128high(l2, l3, 60);
                _k11 = lRot128low(l2, l3, 60);
                _k10 = lRot128high(l10, l11, 60);
                _k9 = lRot128low(l10, l11, 60);
                _k8 = lRot128high(l, l1, 77);
                _k7 = lRot128low(l, l1, 77);
                _k6 = lRot128high(l2, l3, 94);
                _k5 = lRot128low(l2, l3, 94);
                _k4 = lRot128high(l8, l9, 94);
                _k3 = lRot128low(l8, l9, 94);
                _k2 = lRot128high(l, l1, 111);
                _k1 = lRot128low(l, l1, 111);
                _ke6 = lRot128high(l2, l3, 30);
                _ke5 = lRot128low(l2, l3, 30);
                _ke4 = lRot128high(l, l1, 60);
                _ke3 = lRot128low(l, l1, 60);
                _ke2 = lRot128high(l8, l9, 77);
                _ke1 = lRot128low(l8, l9, 77);
            }
        }
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        if(!(cipherparameters instanceof KeyParameter))
        {
            throw new IllegalArgumentException("only simple KeyParameter expected.");
        } else
        {
            setKey(flag, ((KeyParameter)cipherparameters).getKey());
            initialised = true;
            return;
        }
    }

    public String getAlgorithmName()
    {
        return "Camellia";
    }

    public int getBlockSize()
    {
        return 16;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(!initialised)
            throw new IllegalStateException("Camellia engine not initialised");
        if(i + 16 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 16 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(_keyIs128)
            return processBlock128(abyte0, i, abyte1, j);
        else
            return processBlock192or256(abyte0, i, abyte1, j);
    }

    public void reset()
    {
    }

    private byte lRot8(byte byte0, int i)
    {
        return (byte)(byte0 << i | (byte0 & 0xff) >>> 8 - i);
    }

    private int lRot32(int i, int j)
    {
        return i << j | i >>> -j;
    }

    private long lRot128high(long l, long l1, int i)
    {
        if(i < 64)
            l = l << i | l1 >>> -i;
        else
        if(i == 64)
            l = l1;
        else
            l = l1 << i - 64 | l >>> -(i - 64);
        return l;
    }

    private long lRot128low(long l, long l1, int i)
    {
        if(i < 64)
            l1 = l1 << i | l >>> -i;
        else
        if(i == 64)
            l1 = l;
        else
            l1 = l << i - 64 | l1 >>> -(i - 64);
        return l1;
    }

    private long fl(long l, long l1)
    {
        int i = (int)(l >> 32);
        int j = (int)l;
        int k = (int)(l1 >> 32);
        int i1 = (int)l1;
        j ^= lRot32(i & k, 1);
        i ^= j | i1;
        return (long)i << 32 | (long)j & 0xffffffffL;
    }

    private long flInv(long l, long l1)
    {
        int i = (int)(l >> 32);
        int j = (int)l;
        int k = (int)(l1 >> 32);
        int i1 = (int)l1;
        i ^= j | i1;
        j ^= lRot32(i & k, 1);
        return (long)i << 32 | (long)j & 0xffffffffL;
    }

    private long f(long l, long l1)
    {
        long l2 = l ^ l1;
        int i = (int)(l2 >> 32);
        int j = (int)l2;
        byte byte0 = SBOX1[i >> 24 & 0xff];
        byte byte1 = SBOX2[i >> 16 & 0xff];
        byte byte2 = SBOX3[i >> 8 & 0xff];
        byte byte3 = SBOX4[i & 0xff];
        byte byte4 = SBOX2[j >> 24 & 0xff];
        byte byte5 = SBOX3[j >> 16 & 0xff];
        byte byte6 = SBOX4[j >> 8 & 0xff];
        byte byte7 = SBOX1[j & 0xff];
        int k = byte0 ^ byte2 ^ byte3 ^ byte5 ^ byte6 ^ byte7;
        int i1 = byte0 ^ byte1 ^ byte3 ^ byte4 ^ byte6 ^ byte7;
        int j1 = byte0 ^ byte1 ^ byte2 ^ byte4 ^ byte5 ^ byte7;
        int k1 = byte1 ^ byte2 ^ byte3 ^ byte4 ^ byte5 ^ byte6;
        int i2 = byte0 ^ byte1 ^ byte5 ^ byte6 ^ byte7;
        int j2 = byte1 ^ byte2 ^ byte4 ^ byte6 ^ byte7;
        int k2 = byte2 ^ byte3 ^ byte4 ^ byte5 ^ byte7;
        int i3 = byte0 ^ byte3 ^ byte4 ^ byte5 ^ byte6;
        return (long)k << 56 | ((long)i1 & 255L) << 48 | ((long)j1 & 255L) << 40 | ((long)k1 & 255L) << 32 | ((long)i2 & 255L) << 24 | ((long)j2 & 255L) << 16 | ((long)k2 & 255L) << 8 | (long)i3 & 255L;
    }

    private long bytesToWord(byte abyte0[], int i)
    {
        long l = 0L;
        for(int j = 0; j < 8; j++)
            l = (l << 8) + (long)(abyte0[j + i] & 0xff);

        return l;
    }

    private void wordToBytes(long l, byte abyte0[], int i)
    {
        for(int j = 0; j < 8; j++)
        {
            abyte0[(7 - j) + i] = (byte)(int)l;
            l >>>= 8;
        }

    }

    private int processBlock128(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        long l = bytesToWord(abyte0, i);
        long l1 = bytesToWord(abyte0, i + 8);
        l ^= _kw1;
        l1 ^= _kw2;
        l1 ^= f(l, _k1);
        l ^= f(l1, _k2);
        l1 ^= f(l, _k3);
        l ^= f(l1, _k4);
        l1 ^= f(l, _k5);
        l ^= f(l1, _k6);
        l = fl(l, _ke1);
        l1 = flInv(l1, _ke2);
        l1 ^= f(l, _k7);
        l ^= f(l1, _k8);
        l1 ^= f(l, _k9);
        l ^= f(l1, _k10);
        l1 ^= f(l, _k11);
        l ^= f(l1, _k12);
        l = fl(l, _ke3);
        l1 = flInv(l1, _ke4);
        l1 ^= f(l, _k13);
        l ^= f(l1, _k14);
        l1 ^= f(l, _k15);
        l ^= f(l1, _k16);
        l1 ^= f(l, _k17);
        l ^= f(l1, _k18);
        l1 ^= _kw3;
        l ^= _kw4;
        wordToBytes(l1, abyte1, j);
        wordToBytes(l, abyte1, j + 8);
        return 16;
    }

    private int processBlock192or256(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        long l = bytesToWord(abyte0, i);
        long l1 = bytesToWord(abyte0, i + 8);
        l ^= _kw1;
        l1 ^= _kw2;
        l1 ^= f(l, _k1);
        l ^= f(l1, _k2);
        l1 ^= f(l, _k3);
        l ^= f(l1, _k4);
        l1 ^= f(l, _k5);
        l ^= f(l1, _k6);
        l = fl(l, _ke1);
        l1 = flInv(l1, _ke2);
        l1 ^= f(l, _k7);
        l ^= f(l1, _k8);
        l1 ^= f(l, _k9);
        l ^= f(l1, _k10);
        l1 ^= f(l, _k11);
        l ^= f(l1, _k12);
        l = fl(l, _ke3);
        l1 = flInv(l1, _ke4);
        l1 ^= f(l, _k13);
        l ^= f(l1, _k14);
        l1 ^= f(l, _k15);
        l ^= f(l1, _k16);
        l1 ^= f(l, _k17);
        l ^= f(l1, _k18);
        l = fl(l, _ke5);
        l1 = flInv(l1, _ke6);
        l1 ^= f(l, _k19);
        l ^= f(l1, _k20);
        l1 ^= f(l, _k21);
        l ^= f(l1, _k22);
        l1 ^= f(l, _k23);
        l ^= f(l1, _k24);
        l1 ^= _kw3;
        l ^= _kw4;
        wordToBytes(l1, abyte1, j);
        wordToBytes(l, abyte1, j + 8);
        return 16;
    }

    private boolean initialised;
    private boolean _keyIs128;
    private static final int BLOCK_SIZE = 16;
    private static final long MASK8 = 255L;
    private static final long MASK32 = 0xffffffffL;
    private static final long SIGMA1 = 0xa09e667f3bcc908bL;
    private static final long SIGMA2 = 0xb67ae8584caa73b2L;
    private static final long SIGMA3 = 0xc6ef372fe94f82beL;
    private static final long SIGMA4 = 0x54ff53a5f1d36f1cL;
    private static final long SIGMA5 = 0x10e527fade682d1dL;
    private static final long SIGMA6 = 0xb05688c2b3e6c1fdL;
    private long _kw1;
    private long _kw2;
    private long _kw3;
    private long _kw4;
    private long _k1;
    private long _k2;
    private long _k3;
    private long _k4;
    private long _k5;
    private long _k6;
    private long _k7;
    private long _k8;
    private long _k9;
    private long _k10;
    private long _k11;
    private long _k12;
    private long _k13;
    private long _k14;
    private long _k15;
    private long _k16;
    private long _k17;
    private long _k18;
    private long _k19;
    private long _k20;
    private long _k21;
    private long _k22;
    private long _k23;
    private long _k24;
    private long _ke1;
    private long _ke2;
    private long _ke3;
    private long _ke4;
    private long _ke5;
    private long _ke6;
    private final byte SBOX1[] = {
        112, -126, 44, -20, -77, 39, -64, -27, -28, -123, 
        87, 53, -22, 12, -82, 65, 35, -17, 107, -109, 
        69, 25, -91, 33, -19, 14, 79, 78, 29, 101, 
        -110, -67, -122, -72, -81, -113, 124, -21, 31, -50, 
        62, 48, -36, 95, 94, -59, 11, 26, -90, -31, 
        57, -54, -43, 71, 93, 61, -39, 1, 90, -42, 
        81, 86, 108, 77, -117, 13, -102, 102, -5, -52, 
        -80, 45, 116, 18, 43, 32, -16, -79, -124, -103, 
        -33, 76, -53, -62, 52, 126, 118, 5, 109, -73, 
        -87, 49, -47, 23, 4, -41, 20, 88, 58, 97, 
        -34, 27, 17, 28, 50, 15, -100, 22, 83, 24, 
        -14, 34, -2, 68, -49, -78, -61, -75, 122, -111, 
        36, 8, -24, -88, 96, -4, 105, 80, -86, -48, 
        -96, 125, -95, -119, 98, -105, 84, 91, 30, -107, 
        -32, -1, 100, -46, 16, -60, 0, 72, -93, -9, 
        117, -37, -118, 3, -26, -38, 9, 63, -35, -108, 
        -121, 92, -125, 2, -51, 74, -112, 51, 115, 103, 
        -10, -13, -99, 127, -65, -30, 82, -101, -40, 38, 
        -56, 55, -58, 59, -127, -106, 111, 75, 19, -66, 
        99, 46, -23, 121, -89, -116, -97, 110, -68, -114, 
        41, -11, -7, -74, 47, -3, -76, 89, 120, -104, 
        6, 106, -25, 70, 113, -70, -44, 37, -85, 66, 
        -120, -94, -115, -6, 114, 7, -71, 85, -8, -18, 
        -84, 10, 54, 73, 42, 104, 60, 56, -15, -92, 
        64, 40, -45, 123, -69, -55, 67, -63, 21, -29, 
        -83, -12, 119, -57, -128, -98
    };
    private final byte SBOX2[] = new byte[256];
    private final byte SBOX3[] = new byte[256];
    private final byte SBOX4[] = new byte[256];
}
