// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;


// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsCipherSuite, TlsRuntimeException, TlsProtocolHandler

public class TlsNullCipherSuite extends TlsCipherSuite
{

    public TlsNullCipherSuite()
    {
    }

    protected void init(byte abyte0[], byte abyte1[], byte abyte2[])
    {
        throw new TlsRuntimeException("Sorry, init of TLS_NULL_WITH_NULL_NULL is forbidden");
    }

    protected byte[] encodePlaintext(short word0, byte abyte0[], int i, int j)
    {
        byte abyte1[] = new byte[j];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        return abyte1;
    }

    protected byte[] decodeCiphertext(short word0, byte abyte0[], int i, int j, TlsProtocolHandler tlsprotocolhandler)
    {
        byte abyte1[] = new byte[j];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        return abyte1;
    }

    protected short getKeyExchangeAlgorithm()
    {
        return 0;
    }
}
