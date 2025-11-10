// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import java.util.Hashtable;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class HMac
    implements Mac
{

    private static int getByteLength(Digest digest1)
    {
        if(digest1 instanceof ExtendedDigest)
            return ((ExtendedDigest)digest1).getByteLength();
        Integer integer = (Integer)blockLengths.get(digest1.getAlgorithmName());
        if(integer == null)
            throw new IllegalArgumentException("unknown digest passed: " + digest1.getAlgorithmName());
        else
            return integer.intValue();
    }

    public HMac(Digest digest1)
    {
        this(digest1, getByteLength(digest1));
    }

    private HMac(Digest digest1, int i)
    {
        digest = digest1;
        digestSize = digest1.getDigestSize();
        blockLength = i;
        inputPad = new byte[blockLength];
        outputPad = new byte[blockLength];
    }

    public String getAlgorithmName()
    {
        return digest.getAlgorithmName() + "/HMAC";
    }

    public Digest getUnderlyingDigest()
    {
        return digest;
    }

    public void init(CipherParameters cipherparameters)
    {
        digest.reset();
        byte abyte0[] = ((KeyParameter)cipherparameters).getKey();
        if(abyte0.length > blockLength)
        {
            digest.update(abyte0, 0, abyte0.length);
            digest.doFinal(inputPad, 0);
            for(int i = digestSize; i < inputPad.length; i++)
                inputPad[i] = 0;

        } else
        {
            System.arraycopy(abyte0, 0, inputPad, 0, abyte0.length);
            for(int j = abyte0.length; j < inputPad.length; j++)
                inputPad[j] = 0;

        }
        outputPad = new byte[inputPad.length];
        System.arraycopy(inputPad, 0, outputPad, 0, inputPad.length);
        for(int k = 0; k < inputPad.length; k++)
            inputPad[k] ^= 0x36;

        for(int l = 0; l < outputPad.length; l++)
            outputPad[l] ^= 0x5c;

        digest.update(inputPad, 0, inputPad.length);
    }

    public int getMacSize()
    {
        return digestSize;
    }

    public void update(byte byte0)
    {
        digest.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        digest.update(abyte0, i, j);
    }

    public int doFinal(byte abyte0[], int i)
    {
        byte abyte1[] = new byte[digestSize];
        digest.doFinal(abyte1, 0);
        digest.update(outputPad, 0, outputPad.length);
        digest.update(abyte1, 0, abyte1.length);
        int j = digest.doFinal(abyte0, i);
        reset();
        return j;
    }

    public void reset()
    {
        digest.reset();
        digest.update(inputPad, 0, inputPad.length);
    }

    private static final byte IPAD = 54;
    private static final byte OPAD = 92;
    private Digest digest;
    private int digestSize;
    private int blockLength;
    private byte inputPad[];
    private byte outputPad[];
    private static Hashtable blockLengths;

    static 
    {
        blockLengths = new Hashtable();
        blockLengths.put("GOST3411", new Integer(32));
        blockLengths.put("MD2", new Integer(16));
        blockLengths.put("MD4", new Integer(64));
        blockLengths.put("MD5", new Integer(64));
        blockLengths.put("RIPEMD128", new Integer(64));
        blockLengths.put("RIPEMD160", new Integer(64));
        blockLengths.put("SHA-1", new Integer(64));
        blockLengths.put("SHA-224", new Integer(64));
        blockLengths.put("SHA-256", new Integer(64));
        blockLengths.put("SHA-384", new Integer(128));
        blockLengths.put("SHA-512", new Integer(128));
        blockLengths.put("Tiger", new Integer(64));
        blockLengths.put("Whirlpool", new Integer(64));
    }
}
