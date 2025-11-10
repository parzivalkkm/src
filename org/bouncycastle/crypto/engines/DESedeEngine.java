// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            DESEngine

public class DESedeEngine extends DESEngine
{

    public DESedeEngine()
    {
        workingKey1 = null;
        workingKey2 = null;
        workingKey3 = null;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof KeyParameter))
            throw new IllegalArgumentException("invalid parameter passed to DESede init - " + cipherparameters.getClass().getName());
        byte abyte0[] = ((KeyParameter)cipherparameters).getKey();
        byte abyte1[] = new byte[8];
        byte abyte2[] = new byte[8];
        byte abyte3[] = new byte[8];
        if(abyte0.length > 24)
            throw new IllegalArgumentException("key size greater than 24 bytes");
        forEncryption = flag;
        if(abyte0.length == 24)
        {
            System.arraycopy(abyte0, 0, abyte1, 0, abyte1.length);
            System.arraycopy(abyte0, 8, abyte2, 0, abyte2.length);
            System.arraycopy(abyte0, 16, abyte3, 0, abyte3.length);
            workingKey1 = generateWorkingKey(flag, abyte1);
            workingKey2 = generateWorkingKey(!flag, abyte2);
            workingKey3 = generateWorkingKey(flag, abyte3);
        } else
        {
            System.arraycopy(abyte0, 0, abyte1, 0, abyte1.length);
            System.arraycopy(abyte0, 8, abyte2, 0, abyte2.length);
            workingKey1 = generateWorkingKey(flag, abyte1);
            workingKey2 = generateWorkingKey(!flag, abyte2);
            workingKey3 = workingKey1;
        }
    }

    public String getAlgorithmName()
    {
        return "DESede";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(workingKey1 == null)
            throw new IllegalStateException("DESede engine not initialised");
        if(i + 8 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 8 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(forEncryption)
        {
            desFunc(workingKey1, abyte0, i, abyte1, j);
            desFunc(workingKey2, abyte1, j, abyte1, j);
            desFunc(workingKey3, abyte1, j, abyte1, j);
        } else
        {
            desFunc(workingKey3, abyte0, i, abyte1, j);
            desFunc(workingKey2, abyte1, j, abyte1, j);
            desFunc(workingKey1, abyte1, j, abyte1, j);
        }
        return 8;
    }

    public void reset()
    {
    }

    protected static final int BLOCK_SIZE = 8;
    private int workingKey1[];
    private int workingKey2[];
    private int workingKey3[];
    private boolean forEncryption;
}
