// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import javax.crypto.interfaces.PBEKey;

public abstract class CMSPBEKey
    implements PBEKey
{

    public CMSPBEKey(char ac[], byte abyte0[], int i)
    {
        password = ac;
        salt = abyte0;
        iterationCount = i;
    }

    public char[] getPassword()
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

    public String getAlgorithm()
    {
        return "PKCS5S2";
    }

    public String getFormat()
    {
        return "RAW";
    }

    public byte[] getEncoded()
    {
        return null;
    }

    abstract byte[] getEncoded(String s);

    private char password[];
    private byte salt[];
    private int iterationCount;
}
