// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;

public class CombinedHash
    implements Digest
{

    public CombinedHash()
    {
        md5 = new MD5Digest();
        sha1 = new SHA1Digest();
    }

    public String getAlgorithmName()
    {
        return md5.getAlgorithmName() + " and " + sha1.getAlgorithmName() + " for TLS 1.0";
    }

    public int getDigestSize()
    {
        return 36;
    }

    public void update(byte byte0)
    {
        md5.update(byte0);
        sha1.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        md5.update(abyte0, i, j);
        sha1.update(abyte0, i, j);
    }

    public int doFinal(byte abyte0[], int i)
    {
        int j = md5.doFinal(abyte0, i);
        int k = sha1.doFinal(abyte0, i + 16);
        return j + k;
    }

    public void reset()
    {
        md5.reset();
        sha1.reset();
    }

    private Digest md5;
    private Digest sha1;
}
