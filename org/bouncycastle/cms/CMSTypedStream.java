// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public class CMSTypedStream
{
    private class FullReaderStream extends InputStream
    {

        public int read()
            throws IOException
        {
            return _stream.read();
        }

        public int read(byte abyte0[], int i, int j)
            throws IOException
        {
            boolean flag = false;
            int k;
            int l;
            for(l = 0; j != 0 && (k = _stream.read(abyte0, i, j)) > 0; l += k)
            {
                i += k;
                j -= k;
            }

            if(l > 0)
                return l;
            else
                return -1;
        }

        public void close()
            throws IOException
        {
            _stream.close();
        }

        InputStream _stream;

        FullReaderStream(InputStream inputstream, int i)
        {
            _stream = new BufferedInputStream(inputstream, i);
        }
    }


    public CMSTypedStream(InputStream inputstream)
    {
        this(PKCSObjectIdentifiers.data.getId(), inputstream, 32768);
    }

    public CMSTypedStream(String s, InputStream inputstream)
    {
        this(s, inputstream, 32768);
    }

    public CMSTypedStream(String s, InputStream inputstream, int i)
    {
        _oid = s;
        _bufSize = i;
        _in = new FullReaderStream(inputstream, i);
    }

    public String getContentType()
    {
        return _oid;
    }

    public InputStream getContentStream()
    {
        return _in;
    }

    public void drain()
        throws IOException
    {
        for(byte abyte0[] = new byte[_bufSize]; _in.read(abyte0, 0, abyte0.length) > 0;);
        _in.close();
    }

    private static final int BUF_SIZ = 32768;
    private final String _oid;
    private final InputStream _in;
    private final int _bufSize;
}
