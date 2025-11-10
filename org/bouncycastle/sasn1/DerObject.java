// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object, DerGenerator

/**
 * @deprecated Class DerObject is deprecated
 */

public class DerObject extends Asn1Object
{
    private class BasicDerGenerator extends DerGenerator
    {

        public OutputStream getRawOutputStream()
        {
            return _out;
        }

        protected BasicDerGenerator(OutputStream outputstream)
        {
            super(outputstream);
        }
    }


    DerObject(int i, int j, byte abyte0[])
    {
        super(i, j, null);
        _content = abyte0;
    }

    public int getTagNumber()
    {
        return _tagNumber;
    }

    public InputStream getRawContentStream()
    {
        return new ByteArrayInputStream(_content);
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        encode(bytearrayoutputstream);
        return bytearrayoutputstream.toByteArray();
    }

    void encode(OutputStream outputstream)
        throws IOException
    {
        BasicDerGenerator basicdergenerator = new BasicDerGenerator(outputstream);
        basicdergenerator.writeDerEncoded(_baseTag | _tagNumber, _content);
    }

    private byte _content[];
}
