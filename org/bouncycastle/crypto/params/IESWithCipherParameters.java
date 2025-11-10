// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;


// Referenced classes of package org.bouncycastle.crypto.params:
//            IESParameters

public class IESWithCipherParameters extends IESParameters
{

    public IESWithCipherParameters(byte abyte0[], byte abyte1[], int i, int j)
    {
        super(abyte0, abyte1, i);
        cipherKeySize = j;
    }

    public int getCipherKeySize()
    {
        return cipherKeySize;
    }

    private int cipherKeySize;
}
