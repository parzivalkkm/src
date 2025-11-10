// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.*;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            CombinedHash, TlsNullCipherSuite, TlsUtils, TlsProtocolHandler, 
//            TlsCipherSuite

public class RecordStream
{

    protected RecordStream(TlsProtocolHandler tlsprotocolhandler, InputStream inputstream, OutputStream outputstream)
    {
        readSuite = null;
        writeSuite = null;
        handler = tlsprotocolhandler;
        is = inputstream;
        os = outputstream;
        hash1 = new CombinedHash();
        hash2 = new CombinedHash();
        readSuite = new TlsNullCipherSuite();
        writeSuite = readSuite;
    }

    public void readData()
        throws IOException
    {
        short word0 = TlsUtils.readUint8(is);
        TlsUtils.checkVersion(is, handler);
        int i = TlsUtils.readUint16(is);
        byte abyte0[] = decodeAndVerify(word0, is, i);
        handler.processData(word0, abyte0, 0, abyte0.length);
    }

    protected byte[] decodeAndVerify(short word0, InputStream inputstream, int i)
        throws IOException
    {
        byte abyte0[] = new byte[i];
        TlsUtils.readFully(abyte0, inputstream);
        byte abyte1[] = readSuite.decodeCiphertext(word0, abyte0, 0, abyte0.length, handler);
        return abyte1;
    }

    protected void writeMessage(short word0, byte abyte0[], int i, int j)
        throws IOException
    {
        if(word0 == 22)
        {
            hash1.update(abyte0, i, j);
            hash2.update(abyte0, i, j);
        }
        byte abyte1[] = writeSuite.encodePlaintext(word0, abyte0, i, j);
        byte abyte2[] = new byte[abyte1.length + 5];
        TlsUtils.writeUint8(word0, abyte2, 0);
        TlsUtils.writeUint8((short)3, abyte2, 1);
        TlsUtils.writeUint8((short)1, abyte2, 2);
        TlsUtils.writeUint16(abyte1.length, abyte2, 3);
        System.arraycopy(abyte1, 0, abyte2, 5, abyte1.length);
        os.write(abyte2);
        os.flush();
    }

    protected void close()
        throws IOException
    {
        IOException ioexception = null;
        try
        {
            is.close();
        }
        catch(IOException ioexception1)
        {
            ioexception = ioexception1;
        }
        try
        {
            os.close();
        }
        catch(IOException ioexception2)
        {
            ioexception = ioexception2;
        }
        if(ioexception != null)
            throw ioexception;
        else
            return;
    }

    protected void flush()
        throws IOException
    {
        os.flush();
    }

    private TlsProtocolHandler handler;
    private InputStream is;
    private OutputStream os;
    protected CombinedHash hash1;
    protected CombinedHash hash2;
    protected TlsCipherSuite readSuite;
    protected TlsCipherSuite writeSuite;
}
