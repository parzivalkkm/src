// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsProtocolHandler

public abstract class TlsCipherSuite
{

    public TlsCipherSuite()
    {
    }

    protected abstract void init(byte abyte0[], byte abyte1[], byte abyte2[]);

    protected abstract byte[] encodePlaintext(short word0, byte abyte0[], int i, int j);

    protected abstract byte[] decodeCiphertext(short word0, byte abyte0[], int i, int j, TlsProtocolHandler tlsprotocolhandler)
        throws IOException;

    protected abstract short getKeyExchangeAlgorithm();

    protected static final short KE_RSA = 1;
    protected static final short KE_RSA_EXPORT = 2;
    protected static final short KE_DHE_DSS = 3;
    protected static final short KE_DHE_DSS_EXPORT = 4;
    protected static final short KE_DHE_RSA = 5;
    protected static final short KE_DHE_RSA_EXPORT = 6;
    protected static final short KE_DH_DSS = 7;
    protected static final short KE_DH_RSA = 8;
    protected static final short KE_DH_anon = 9;
}
