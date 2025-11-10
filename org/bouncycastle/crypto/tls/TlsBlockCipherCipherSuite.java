// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsCipherSuite, TlsMac, TlsUtils, TlsProtocolHandler

public class TlsBlockCipherCipherSuite extends TlsCipherSuite
{

    protected TlsBlockCipherCipherSuite(BlockCipher blockcipher, BlockCipher blockcipher1, Digest digest, Digest digest1, int i, short word0)
    {
        encryptCipher = blockcipher;
        decryptCipher = blockcipher1;
        writeDigest = digest;
        readDigest = digest1;
        cipherKeySize = i;
        keyExchange = word0;
    }

    protected void init(byte abyte0[], byte abyte1[], byte abyte2[])
    {
        int i = 2 * cipherKeySize + 2 * writeDigest.getDigestSize() + 2 * encryptCipher.getBlockSize();
        byte abyte3[] = new byte[i];
        byte abyte4[] = new byte[abyte1.length + abyte2.length];
        System.arraycopy(abyte1, 0, abyte4, abyte2.length, abyte1.length);
        System.arraycopy(abyte2, 0, abyte4, 0, abyte2.length);
        TlsUtils.PRF(abyte0, TlsUtils.toByteArray("key expansion"), abyte4, abyte3);
        int j = 0;
        writeMac = new TlsMac(writeDigest, abyte3, j, writeDigest.getDigestSize());
        j += writeDigest.getDigestSize();
        readMac = new TlsMac(readDigest, abyte3, j, readDigest.getDigestSize());
        j += readDigest.getDigestSize();
        initCipher(true, encryptCipher, abyte3, cipherKeySize, j, j + cipherKeySize * 2);
        j += cipherKeySize;
        initCipher(false, decryptCipher, abyte3, cipherKeySize, j, j + cipherKeySize + decryptCipher.getBlockSize());
    }

    private void initCipher(boolean flag, BlockCipher blockcipher, byte abyte0[], int i, int j, int k)
    {
        KeyParameter keyparameter = new KeyParameter(abyte0, j, i);
        ParametersWithIV parameterswithiv = new ParametersWithIV(keyparameter, abyte0, k, blockcipher.getBlockSize());
        blockcipher.init(flag, parameterswithiv);
    }

    protected byte[] encodePlaintext(short word0, byte abyte0[], int i, int j)
    {
        int k = encryptCipher.getBlockSize();
        int l = k - (j + writeMac.getSize() + 1) % k;
        int i1 = j + writeMac.getSize() + l + 1;
        byte abyte1[] = new byte[i1];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        byte abyte2[] = writeMac.calculateMac(word0, abyte0, i, j);
        System.arraycopy(abyte2, 0, abyte1, j, abyte2.length);
        int j1 = j + abyte2.length;
        for(int k1 = 0; k1 <= l; k1++)
            abyte1[k1 + j1] = (byte)l;

        for(int l1 = 0; l1 < i1; l1 += k)
            encryptCipher.processBlock(abyte1, l1, abyte1, l1);

        return abyte1;
    }

    protected byte[] decodeCiphertext(short word0, byte abyte0[], int i, int j, TlsProtocolHandler tlsprotocolhandler)
        throws IOException
    {
        int k = decryptCipher.getBlockSize();
        boolean flag = false;
        for(int l = 0; l < j; l += k)
            decryptCipher.processBlock(abyte0, l + i, abyte0, l + i);

        byte byte0 = abyte0[(i + j) - 1];
        if((i + j) - 1 - byte0 < 0)
        {
            flag = true;
            byte0 = 0;
        } else
        {
            for(int i1 = 0; i1 <= byte0; i1++)
                if(abyte0[(i + j) - 1 - i1] != byte0)
                    flag = true;

        }
        int j1 = j - readMac.getSize() - byte0 - 1;
        byte abyte1[] = readMac.calculateMac(word0, abyte0, i, j1);
        for(int k1 = 0; k1 < abyte1.length; k1++)
            if(abyte0[i + j1 + k1] != abyte1[k1])
                flag = true;

        if(flag)
            tlsprotocolhandler.failWithError((short)2, (short)20);
        byte abyte2[] = new byte[j1];
        System.arraycopy(abyte0, i, abyte2, 0, j1);
        return abyte2;
    }

    protected short getKeyExchangeAlgorithm()
    {
        return keyExchange;
    }

    private BlockCipher encryptCipher;
    private BlockCipher decryptCipher;
    private Digest writeDigest;
    private Digest readDigest;
    private int cipherKeySize;
    private short keyExchange;
    private TlsMac writeMac;
    private TlsMac readMac;
}
