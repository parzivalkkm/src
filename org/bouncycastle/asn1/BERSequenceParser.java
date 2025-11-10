// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            BERSequence, ASN1SequenceParser, ASN1ObjectParser, DEREncodable, 
//            DERObject

public class BERSequenceParser
    implements ASN1SequenceParser
{

    BERSequenceParser(ASN1ObjectParser asn1objectparser)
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
        return new BERSequence(_parser.readVector());
    }

    private ASN1ObjectParser _parser;
}
