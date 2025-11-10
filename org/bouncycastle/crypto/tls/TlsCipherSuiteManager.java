// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.engines.AESFastEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsBlockCipherCipherSuite, TlsUtils, TlsProtocolHandler, TlsCipherSuite

public class TlsCipherSuiteManager
{

    public TlsCipherSuiteManager()
    {
    }

    protected static void writeCipherSuites(OutputStream outputstream)
        throws IOException
    {
        TlsUtils.writeUint16(12, outputstream);
        TlsUtils.writeUint16(57, outputstream);
        TlsUtils.writeUint16(51, outputstream);
        TlsUtils.writeUint16(22, outputstream);
        TlsUtils.writeUint16(53, outputstream);
        TlsUtils.writeUint16(47, outputstream);
        TlsUtils.writeUint16(10, outputstream);
    }

    protected static TlsCipherSuite getCipherSuite(int i, TlsProtocolHandler tlsprotocolhandler)
        throws IOException
    {
        switch(i)
        {
        case 10: // '\n'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new DESedeEngine()), new CBCBlockCipher(new DESedeEngine()), new SHA1Digest(), new SHA1Digest(), 24, (short)1);

        case 22: // '\026'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new DESedeEngine()), new CBCBlockCipher(new DESedeEngine()), new SHA1Digest(), new SHA1Digest(), 24, (short)5);

        case 47: // '/'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new AESFastEngine()), new CBCBlockCipher(new AESFastEngine()), new SHA1Digest(), new SHA1Digest(), 16, (short)1);

        case 51: // '3'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new AESFastEngine()), new CBCBlockCipher(new AESFastEngine()), new SHA1Digest(), new SHA1Digest(), 16, (short)5);

        case 53: // '5'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new AESFastEngine()), new CBCBlockCipher(new AESFastEngine()), new SHA1Digest(), new SHA1Digest(), 32, (short)1);

        case 57: // '9'
            return new TlsBlockCipherCipherSuite(new CBCBlockCipher(new AESFastEngine()), new CBCBlockCipher(new AESFastEngine()), new SHA1Digest(), new SHA1Digest(), 32, (short)5);
        }
        tlsprotocolhandler.failWithError((short)2, (short)40);
        return null;
    }

    private static final int TLS_RSA_WITH_3DES_EDE_CBC_SHA = 10;
    private static final int TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = 22;
    private static final int TLS_RSA_WITH_AES_128_CBC_SHA = 47;
    private static final int TLS_DHE_RSA_WITH_AES_128_CBC_SHA = 51;
    private static final int TLS_RSA_WITH_AES_256_CBC_SHA = 53;
    private static final int TLS_DHE_RSA_WITH_AES_256_CBC_SHA = 57;
}
