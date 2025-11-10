// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            BERSet, ASN1SetParser, ASN1ObjectParser, DEREncodable, 
//            DERObject

public class BERSetParser
    implements ASN1SetParser
{

    BERSetParser(ASN1ObjectParser asn1objectparser)
    {
        _parser = asn1objectparser;
    }

    public DEREncodable readObject()
        throws IOException
    {
        return _parser.readObject();
    }

    public DERObject getDERObject()
    {
        return new BERSet(_parser.readVector());
    }

    private ASN1ObjectParser _parser;
}
