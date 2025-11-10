// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            BERGenerator, DEROctetString

public class BEROctetStringGenerator extends BERGenerator
{
    private class BufferedBEROctetStream extends OutputStream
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

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            do
            {
                if(j <= 0)
                    break;
                int k = Math.min(j, _buf.length - _off);
                System.arraycopy(abyte0, i, _buf, _off, k);
                _off += k;
                if(_off < _buf.length)
                    break;
                _out.write((new DEROctetString(_buf)).getEncoded());
                _off = 0;
                i += k;
                j -= k;
            } while(true);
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
            writeBEREnd();
        }

        private byte _buf[];
        private int _off;

        BufferedBEROctetStream(byte abyte0[])
        {
            _buf = abyte0;
            _off = 0;
        }
    }


    public BEROctetStringGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        writeBERHeader(36);
    }

    public BEROctetStringGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        writeBERHeader(36);
    }

    public OutputStream getOctetOutputStream()
    {
        return getOctetOutputStream(new byte[1000]);
    }

    public OutputStream getOctetOutputStream(byte abyte0[])
    {
        return new BufferedBEROctetStream(abyte0);
    }
}
