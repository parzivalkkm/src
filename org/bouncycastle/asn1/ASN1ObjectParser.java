// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1StreamParser, ASN1EncodableVector, DEREncodable

public class ASN1ObjectParser
{

    protected ASN1ObjectParser(int i, int j, InputStream inputstream)
    {
        _baseTag = i;
        _tagNumber = j;
        _aIn = new ASN1StreamParser(inputstream);
    }

    int getTagNumber()
    {
        return _tagNumber;
    }

    int getBaseTag()
    {
        return _baseTag;
    }

    DEREncodable readObject()
        throws IOException
    {
        return _aIn.readObject();
    }

    ASN1EncodableVector readVector()
        throws IllegalStateException
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        DEREncodable derencodable;
        try
        {
            while((derencodable = readObject()) != null) 
                asn1encodablevector.add(derencodable.getDERObject());
        }
        catch(IOException ioexception)
        {
            throw new IllegalStateException(ioexception.getMessage());
        }
        return asn1encodablevector;
    }

    private int _baseTag;
    private int _tagNumber;
    private ASN1StreamParser _aIn;
}
