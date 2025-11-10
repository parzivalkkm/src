// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsProtocolHandler

public class TlsInputStream extends InputStream
{

    TlsInputStream(TlsProtocolHandler tlsprotocolhandler)
    {
        buf = new byte[1];
        handler = null;
        handler = tlsprotocolhandler;
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        return handler.readApplicationData(abyte0, i, j);
    }

    public int read()
        throws IOException
    {
        if(read(buf) < 0)
            return -1;
        else
            return buf[0] & 0xff;
    }

    public void close()
        throws IOException
    {
        handler.close();
    }

    private byte buf[];
    private TlsProtocolHandler handler;
}
