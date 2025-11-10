// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.DEROctetString;

// Referenced classes of package org.bouncycastle.sasn1:
//            BerGenerator

/**
 * @deprecated Class BerOctetStringGenerator is deprecated
 */

public class BerOctetStringGenerator extends BerGenerator
{
    private class BufferedBerOctetStream extends OutputStream
    {

        public void write(int i)
            throws IOException
        {
            _buf[_off++] = (byte)i;
            if(_off == _buf.length)
            {
                _out.write((new DEROctetString(_buf)).getEncoded());
                _off = 0;
            }
        }

        public void close()
            throws IOException
        {
            if(_off != 0)
            {
                byte abyte0[] = new byte[_off];
                System.arraycopy(_buf, 0, abyte0, 0, _off);
                _out.write((new DEROctetString(abyte0)).getEncoded());
            }
            writeBerEnd();
        }

        private byte _buf[];
        private int _off;

        BufferedBerOctetStream(byte abyte0[])
        {
            _buf = abyte0;
            _off = 0;
        }
    }

    private class BerOctetStream extends OutputStream
    {

        public void write(int i)
            throws IOException
        {
            _buf[0] = (byte)i;
            _out.write((new DEROctetString(_buf)).getEncoded());
        }

        public void write(byte abyte0[])
            throws IOException
        {
            _out.write((new DEROctetString(abyte0)).getEncoded());
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            byte abyte1[] = new byte[j];
            System.arraycopy(abyte0, i, abyte1, 0, j);
            _out.write((new DEROctetString(abyte1)).getEncoded());
        }

        public void close()
            throws IOException
        {
            writeBerEnd();
        }

        private byte _buf[];

        private BerOctetStream()
        {
            _buf = new byte[1];
        }

    }


    public BerOctetStringGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        writeBerHeader(36);
    }

    public BerOctetStringGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        writeBerHeader(36);
    }

    public OutputStream getOctetOutputStream()
    {
        return new BerOctetStream();
    }

    public OutputStream getOctetOutputStream(byte abyte0[])
    {
        return new BufferedBerOctetStream(abyte0);
    }
}
