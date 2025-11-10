// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsProtocolHandler

public class TlsOuputStream extends OutputStream
{

    TlsOuputStream(TlsProtocolHandler tlsprotocolhandler)
    {
        buf = new byte[1];
        handler = tlsprotocolhandler;
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        handler.writeData(abyte0, i, j);
    }

    public void write(int i)
        throws IOException
    {
        buf[0] = (byte)i;
        write(buf, 0, 1);
    }

    /**
     * @deprecated Method cose is deprecated
     */

    public void cose()
        throws IOException
    {
        handler.close();
    }

    public void close()
        throws IOException
    {
        handler.close();
    }

    public void flush()
        throws IOException
    {
        handler.flush();
    }

    private byte buf[];
    private TlsProtocolHandler handler;
}
