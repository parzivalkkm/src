// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto;


// Referenced classes of package org.bouncycastle.crypto:
//            CipherParameters

public abstract class PBEParametersGenerator
{

    protected PBEParametersGenerator()
    {
    }

    public void init(byte abyte0[], byte abyte1[], int i)
    {
        password = abyte0;
        salt = abyte1;
        iterationCount = i;
    }

    public byte[] getPassword()
    {
        return password;
    }

    public byte[] getSalt()
    {
        return salt;
    }

    public int getIterationCount()
    {
        return iterationCount;
    }

    public abstract CipherParameters generateDerivedParameters(int i);

    public abstract CipherParameters generateDerivedParameters(int i, int j);

    public abstract CipherParameters generateDerivedMacParameters(int i);

    public static byte[] PKCS5PasswordToBytes(char ac[])
    {
        byte abyte0[] = new byte[ac.length];
        for(int i = 0; i != abyte0.length; i++)
            abyte0[i] = (byte)ac[i];

        return abyte0;
    }

    public static byte[] PKCS12PasswordToBytes(char ac[])
    {
        if(ac.length > 0)
        {
            byte abyte0[] = new byte[(ac.length + 1) * 2];
            for(int i = 0; i != ac.length; i++)
            {
                abyte0[i * 2] = (byte)(ac[i] >>> 8);
                abyte0[i * 2 + 1] = (byte)ac[i];
            }

            return abyte0;
        } else
        {
            return new byte[0];
        }
    }

    protected byte password[];
    protected byte salt[];
    protected int iterationCount;
}
