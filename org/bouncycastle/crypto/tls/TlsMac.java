// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsUtils

public class TlsMac
{

    protected TlsMac(Digest digest, byte abyte0[], int i, int j)
    {
        mac = new HMac(digest);
        KeyParameter keyparameter = new KeyParameter(abyte0, i, j);
        mac.init(keyparameter);
        seqNo = 0L;
    }

    protected int getSize()
    {
        return mac.getMacSize();
    }

    protected byte[] calculateMac(short word0, byte abyte0[], int i, int j)
    {
        byte abyte2[];
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        TlsUtils.writeUint64(seqNo++, bytearrayoutputstream);
        TlsUtils.writeUint8(word0, bytearrayoutputstream);
        TlsUtils.writeVersion(bytearrayoutputstream);
        TlsUtils.writeUint16(j, bytearrayoutputstream);
        bytearrayoutputstream.write(abyte0, i, j);
        byte abyte1[] = bytearrayoutputstream.toByteArray();
        mac.update(abyte1, 0, abyte1.length);
        abyte2 = new byte[mac.getMacSize()];
        mac.doFinal(abyte2, 0);
        mac.reset();
        return abyte2;
        IOException ioexception;
        ioexception;
        throw new IllegalStateException("Internal error during mac calculation");
    }

    private long seqNo;
    private HMac mac;
}
