// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            ConstructedOctetStream, BERConstructedOctetString, ASN1OctetStringParser, ASN1ObjectParser, 
//            DERObject

public class BEROctetStringParser
    implements ASN1OctetStringParser
{

    protected BEROctetStringParser(ASN1ObjectParser asn1objectparser)
    {
        _parser = asn1objectparser;
    }

    public InputStream getOctetStream()
    {
        return new ConstructedOctetStream(_parser);
    }

    public DERObject getDERObject()
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        InputStream inputstream = getOctetStream();
        int i;
        try
        {
            while((i = inputstream.read()) >= 0) 
                bytearrayoutputstream.write(i);
        }
        catch(IOException ioexception)
        {
            throw new IllegalStateException("IOException converting stream to byte array: " + ioexception.getMessage());
        }
        return new BERConstructedOctetString(bytearrayoutputstream.toByteArray());
    }

    private ASN1ObjectParser _parser;
}
