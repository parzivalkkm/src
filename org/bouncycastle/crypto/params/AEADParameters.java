// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            KeyParameter

public class AEADParameters
    implements CipherParameters
{

    public AEADParameters(KeyParameter keyparameter, int i, byte abyte0[], byte abyte1[])
    {
        key = keyparameter;
        nonce = abyte0;
        macSize = i;
        associatedText = abyte1;
    }

    public KeyParameter getKey()
    {
        return key;
    }

    public int getMacSize()
    {
        return macSize;
    }

    public byte[] getAssociatedText()
    {
        return associatedText;
    }

    public byte[] getNonce()
    {
        return nonce;
    }

    private byte associatedText[];
    private byte nonce[];
    private KeyParameter key;
    private int macSize;
}
